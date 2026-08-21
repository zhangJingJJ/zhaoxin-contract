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

package cn.afterturn.easypoi.handler.inter;

/**
 * 批注接口
 *
 * @author jueyue
 * @date 2021年2月20日
 * @since 4.4
 */
public interface ICommentHandler {

    /**
     * 获取作者
     *
     * @return 作者
     */
    default String getAuthor() {
        return null;
    }

    /**
     * 获取当前列名称的批注
     *
     * @param name 列名称
     * @return 批注内容
     */
    default String getComment(String name) {
        return null;
    }

    /**
     * 获取当前Cell的批注
     *
     * @param name 注列名称
     * @param val  属性值
     * @return 批注内容
     */
    default String getComment(String name, Object val) {
        return null;
    }

}
