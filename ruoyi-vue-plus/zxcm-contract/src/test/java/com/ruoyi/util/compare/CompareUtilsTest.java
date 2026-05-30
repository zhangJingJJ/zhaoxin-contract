/*
 * Copyright (c) 2021-2026 山西肇新科技有限公司 (Shanxi Zhaoxin Technology Co., Ltd.)
 * 合同管理系统 / Contract Management System
 * 官网 / Website: http://zhaoxinms.com
 *
 * 我们立志打造国内最好的合同系统。
 * We are committed to building the best contract management system in China.
 *
 * 本项目基于 RuoYi-Vue-Plus (MIT License) 二次开发。
 * Built upon RuoYi-Vue-Plus. Licensed under the MIT License.
 * See the LICENSE file in the project root for full license text.
 */

package com.ruoyi.util.compare;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.ruoyi.common.core.service.DictService;

import cn.hutool.extra.spring.SpringUtil;

/**
 * {@link CompareUtils} 合同字段变更追踪工具单元测试。
 *
 * <p>对应文档：docs/核心实现.md 第 1 节「合同字段变更追踪」。验证以下行为：</p>
 * <ul>
 *   <li>仅 {@code @Compare} 标注的字段参与比对；</li>
 *   <li>只返回有变化的字段，无变化字段不输出；</li>
 *   <li>{@code showDetail=false} 只提示「XX 修改」，不暴露具体值；</li>
 *   <li>{@code dict} 字段做字典码到标签的语义化转换；</li>
 *   <li>{@code dateFormat} 字段按指定格式格式化；</li>
 *   <li>源对象为空时仅罗列目标对象的非空字段（新建场景）；</li>
 *   <li>{@code ignoreCompareFields} 可忽略指定字段。</li>
 * </ul>
 *
 * @author zhaoxinms
 */
@DisplayName("合同字段变更追踪 CompareUtils 测试")
class CompareUtilsTest {

    private static AnnotationConfigApplicationContext context;

    /**
     * CompareUtils 内部通过 SpringUtils.getBean(DictService.class) 获取字典服务，
     * 这里注入一个可预测的桩实现，使测试自包含、不依赖真实数据库。
     */
    @BeforeAll
    static void setUp() {
        context = new AnnotationConfigApplicationContext();
        context.registerBean(DictService.class, StubDictService::new);
        context.refresh();
        // 让 SpringUtils（继承自 hutool SpringUtil）能够取到上述上下文
        new SpringUtil().setApplicationContext(context);
    }

    @AfterAll
    static void tearDown() {
        if (context != null) {
            context.close();
        }
    }

    @Test
    @DisplayName("只返回发生变化的字段")
    void shouldReturnOnlyChangedFields() {
        Contract source = baseContract();
        Contract target = baseContract();
        target.setContractName("采购合同B"); // 仅改名称

        String result = new CompareUtils<Contract>().compare(source, target);

        assertTrue(result.contains("[合同名称：采购合同A -> 采购合同B]"), result);
        // 金额未变，不应出现在结果中
        assertFalse(result.contains("合同金额"), result);
    }

    @Test
    @DisplayName("完全相同的对象返回空字符串")
    void shouldReturnEmptyWhenNoChange() {
        Contract source = baseContract();
        Contract target = baseContract();

        String result = new CompareUtils<Contract>().compare(source, target);

        assertEquals("", result);
    }

    @Test
    @DisplayName("未标注 @Compare 的字段不参与比对")
    void shouldIgnoreFieldsWithoutAnnotation() {
        Contract source = baseContract();
        Contract target = baseContract();
        target.setInternalRemark("仅内部备注变化"); // 该字段无 @Compare 注解

        String result = new CompareUtils<Contract>().compare(source, target);

        assertEquals("", result);
    }

    @Test
    @DisplayName("showDetail=false 只提示修改，不暴露具体值")
    void shouldHideDetailWhenShowDetailFalse() {
        Contract source = baseContract();
        Contract target = baseContract();
        target.setAttachment("new-file.pdf");

        String result = new CompareUtils<Contract>().compare(source, target);

        assertTrue(result.contains("附件修改"), result);
        assertFalse(result.contains("new-file.pdf"), result);
    }

    @Test
    @DisplayName("dict 字段做字典码到标签的语义化转换")
    void shouldTranslateDictValue() {
        Contract source = baseContract();
        Contract target = baseContract();
        source.setContractType("1");
        target.setContractType("2");

        String result = new CompareUtils<Contract>().compare(source, target);

        // 桩字典：1 -> 采购合同，2 -> 销售合同
        assertTrue(result.contains("[合同类型：采购合同 -> 销售合同]"), result);
        assertFalse(result.contains("-> 2]"), result);
    }

    @Test
    @DisplayName("dateFormat 字段按指定格式格式化")
    void shouldFormatDateField() {
        Contract source = baseContract();
        Contract target = baseContract();
        // 2024-01-01 与 2024-02-02
        source.setEffectiveTime(date(2024, 1, 1));
        target.setEffectiveTime(date(2024, 2, 2));

        String result = new CompareUtils<Contract>().compare(source, target);

        assertTrue(result.contains("[生效日期：2024-01-01 -> 2024-02-02]"), result);
    }

    @Test
    @DisplayName("源对象为空时仅罗列目标对象的非空字段")
    void shouldListTargetFieldsWhenSourceNull() {
        Contract target = baseContract();

        String result = new CompareUtils<Contract>().compare(null, target);

        assertTrue(result.contains("[合同名称：采购合同A]"), result);
        // 不显示「-> 」的变化格式
        assertFalse(result.contains("->"), result);
    }

    @Test
    @DisplayName("ignoreCompareFields 可忽略指定字段")
    void shouldRespectIgnoreFields() {
        Contract source = baseContract();
        Contract target = baseContract();
        target.setContractName("采购合同B");

        String result = new CompareUtils<Contract>()
            .compare(source, target, Arrays.asList("contractName"));

        assertEquals("", result);
    }

    @Test
    @DisplayName("多个字段同时变化都应被识别")
    void shouldDetectMultipleChanges() {
        Contract source = baseContract();
        Contract target = baseContract();
        target.setContractName("采购合同B");
        target.setAmount("200000");

        String result = new CompareUtils<Contract>().compare(source, target);

        assertTrue(result.contains("合同名称"), result);
        assertTrue(result.contains("合同金额"), result);
    }

    private Contract baseContract() {
        Contract c = new Contract();
        c.setContractName("采购合同A");
        c.setAmount("100000");
        c.setContractType("1");
        c.setAttachment("file-a.pdf");
        c.setEffectiveTime(date(2024, 1, 1));
        c.setInternalRemark("内部备注");
        return c;
    }

    /** 构造一个不含时分秒的日期（month 为自然月，1=一月）。 */
    private static Date date(int year, int month, int day) {
        Calendar cal = Calendar.getInstance();
        cal.clear();
        cal.set(year, month - 1, day);
        return cal.getTime();
    }

    /**
     * 测试用合同对象，覆盖 @Compare 的各种配置。
     */
    static class Contract {
        @Compare(value = "合同名称")
        private String contractName;

        @Compare(value = "合同金额")
        private String amount;

        @Compare(value = "合同类型", dict = "contract_type")
        private String contractType;

        @Compare(value = "附件", showDetail = false)
        private String attachment;

        @Compare(value = "生效日期", dateFormat = "yyyy-MM-dd")
        private Date effectiveTime;

        /** 无 @Compare 注解，不应参与比对 */
        private String internalRemark;

        void setContractName(String v) { this.contractName = v; }
        void setAmount(String v) { this.amount = v; }
        void setContractType(String v) { this.contractType = v; }
        void setAttachment(String v) { this.attachment = v; }
        void setEffectiveTime(Date v) { this.effectiveTime = v; }
        void setInternalRemark(String v) { this.internalRemark = v; }
    }

    /**
     * 字典服务桩：把合同类型码翻译成可读标签。
     */
    static class StubDictService implements DictService {
        @Override
        public String getDictLabel(String dictType, String dictValue, String separator) {
            if ("contract_type".equals(dictType)) {
                if ("1".equals(dictValue)) {
                    return "采购合同";
                }
                if ("2".equals(dictValue)) {
                    return "销售合同";
                }
            }
            return dictValue;
        }

        @Override
        public String getDictValue(String dictType, String dictLabel, String separator) {
            return dictLabel;
        }
    }
}
