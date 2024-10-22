package com.ruoyi.conf.controller;

import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.ruoyi.common.annotation.RepeatSubmit;
import com.ruoyi.common.config.RuoYiConfig;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.service.DictService;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.spring.SpringUtils;
import com.ruoyi.conf.domain.TContractCounterpart;
import com.ruoyi.conf.domain.bo.TContractCounterpartBo;
import com.ruoyi.conf.enums.PartnerEnums;
import com.ruoyi.conf.mapper.TContractCounterpartMapper;
import com.ruoyi.system.service.ISysConfigService;

import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import cn.hutool.http.HttpUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;

@Validated
@Api(value = "天眼查结果", tags = {"天眼查结果"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/conf/tyc")
public class TycController extends BaseController {

    @Value("${tianyancha.url}")
    private String tianyanchaUrl;

    private String tianyanchaToken;
    @Autowired
    private RuoYiConfig config;

    @Autowired
    private TContractCounterpartMapper contracctCounterpartMapper;
    @Autowired
    private DictService dictService;
    
    // 获取企业的基本信息
    @ApiOperation("获取企业的基本信息")
    @GetMapping("/searchCompany")
    @RepeatSubmit()
    public R<Map<String, String>> searchCompany(@RequestParam String keyword) {
        
        if(StringUtils.isEmpty(keyword)) {
            throw new ServiceException("请输入合作方名称");
        }
        
        // 获取是否启用天眼查验证组织机构代码
        String enable = SpringUtils.getBean(ISysConfigService.class).selectConfigByKey("sys.tianyancha.usccEnable");
        if("true".equals(enable)) { 
            // 获取天眼查token
            tianyanchaToken = SpringUtils.getBean(ISysConfigService.class).selectConfigByKey("sys.tianyancha.token");
            String url = "search/2.0?word=" + keyword;
            JSONObject basicJsonObject = executeGet(url);
            if (basicJsonObject.containsKey("error_code")) {
                int code = basicJsonObject.getIntValue("error_code");
                if (code == 300000) {
                    throw new ServiceException("天眼查提示：经查无结果");
                } else if (code == 300001) {
                    throw new ServiceException("天眼查提示：请求失败");
                } else if (code == 300002) {
                    throw new ServiceException("天眼查提示：账号失效");
                } else if (code == 300003) {
                    throw new ServiceException("天眼查提示：账号过期");
                } else if (code == 300004) {
                    throw new ServiceException("天眼查提示：访问频率过快");
                } else if (code == 300005) {
                    throw new ServiceException("天眼查提示：无权限访问此api");
                } else if (code == 300006) {
                    throw new ServiceException("天眼查提示：余额不足");
                } else if (code == 300007) {
                    throw new ServiceException("天眼查提示：剩余次数不足");
                } else if (code == 300008) {
                    throw new ServiceException("天眼查提示：缺少必要参数");
                } else if (code == 300009) {
                    throw new ServiceException("天眼查提示：账号信息有误");
                } else if (code == 300010) {
                    throw new ServiceException("天眼查提示：URL不存在");
                } else if (code == 300011) {
                    throw new ServiceException("天眼查提示：此IP无权限访问此api");
                } else if (code == 300012) {
                    throw new ServiceException("天眼查提示：报告生成中");
                }
            }
            
            JSONObject basicResultValue = basicJsonObject.getJSONObject("result");
            if (basicResultValue == null) {
                throw new ServiceException("查询合作方信息失败，请检查合作方名称是否正确");
            }
            int total = basicResultValue.getIntValue("total");
            if(total == 0) {
                throw new ServiceException("查询合作方信息失败，请检查合作方名称是否正确");
            } else {
                //获取第一个结果进行比较
                JSONObject searchResult = basicResultValue.getJSONArray("items").getJSONObject(0);
                String companyName = searchResult.getString("name");
                String matchType = searchResult.getString("matchType");
                
                if(matchType.equals("公司名称匹配")) {
                    if(companyName.equals(keyword)) {
                        String creditCode = searchResult.getString("creditCode");//信用代码
                        String regStatus = searchResult.getString("regStatus"); //存续状态
                        String regCapital = searchResult.getString("regCapital"); //注册资本金
                        String legalPersonName = searchResult.getString("legalPersonName"); //法人
                        String estiblishTime = searchResult.getString("estiblishTime"); //成立时间
                        String base = searchResult.getString("base"); //省份
                        
                        //将存续状态转为字典
                        String businessStatus = dictService.getDictValue("BUSINESS_STATUS", regStatus);   
                        
                        //返回匹配的结果
                        Map<String,String> map = new HashMap<String,String>();
                        map.put("creditCode", creditCode);
                        map.put("regStatus", businessStatus);
                        map.put("regCapital", regCapital);
                        map.put("legalPersonName", legalPersonName);
                        map.put("base", base);
                        map.put("estiblishTime", estiblishTime);
                        return R.ok(map);
                    } else {
                        throw new ServiceException("匹配到多个数据，请输入完整的合作方名称");
                    }
                } else {
                    throw new ServiceException("匹配到多个数据，请输入完整的合作方名称");
                }
            }
        } else {
            throw new ServiceException("该功能未启用");
        }
    }

    // 企业工商详细信息
    @ApiOperation("企业工商详细信息查询")
    @GetMapping("/basicInfo")
    public R<Map<String, Object>> basicInfo1(@RequestParam String keyword, @RequestParam String forceUpdate) {

        // 获取是否启用天眼查
        String enable = SpringUtils.getBean(ISysConfigService.class).selectConfigByKey("sys.tianyancha.enable");
        // 获取天眼查token
        tianyanchaToken = SpringUtils.getBean(ISysConfigService.class).selectConfigByKey("sys.tianyancha.token");
        String demoMode = SpringUtils.getBean(ISysConfigService.class).selectConfigByKey("sys.tianyancha.demoMode");

        if (StringUtils.isEmpty(tianyanchaToken) || !enable.equals("true")) {
            throw new ServiceException("天眼查未配置，请先配置后再使用");
        }
        if ("true".equals(demoMode)) {
            String tycResult =
                "{\"actualCapital\":\"1342128万人民币\",\"zyrylist\":[{\"name\":\"李彦宏\",\"logo\":\"https://imgh.tianyancha.com/logo/human/2c89a37665fe7374a23694bad46330ba_d200x200.png\",\"id\":1984012283,\"type\":2,\"hcgid\":\"1984012283-c22822\",\"typeJoin\":[\"执行董事\"]},{\"name\":\"梁志祥\",\"logo\":\"https://imgh.tianyancha.com/logo/human/97a584da0003268e8025349fc3c9153f_d200x200.png\",\"id\":2020172991,\"type\":2,\"hcgid\":\"2020172991-c22822\",\"typeJoin\":[\"经理\"]},{\"name\":\"崔珊珊\",\"logo\":\"https://imgh.tianyancha.com/logo/human/086164804ac49f1d8c8ba0a9179017f2_d200x200.png\",\"id\":1905070872,\"type\":2,\"hcgid\":\"1905070872-c22822\",\"typeJoin\":[\"监事\"]}],\"regStatus\":\"存续\",\"wfxxJsonObject\":[],\"estiblishTime\":\"991670400000\",\"regCapital\":\"1342128万人民币\",\"regInstitute\":\"北京市海淀区市场监督管理局\",\"businessScope\":\"一般项目：技术服务、技术开发、技术咨询、技术交流、技术转让、技术推广；计算机软硬件及辅助设备零售；软件开发；计算机系统服务；信息系统集成服务；数据处理服务；数字内容制作服务（不含出版发行）；软件销售；计算机软硬件及辅助设备批发；电子产品销售；电子元器件批发；电子元器件零售；机械设备租赁；广告制作；广告发布；广告设计、代理；专业设计服务；市场营销策划；会议及展览服务；信息技术咨询服务；企业管理咨询；社会经济咨询服务；家用电器销售；机械设备销售；五金产品零售；五金产品批发；玩具、动漫及游艺用品销售；游艺用品及室内游艺器材销售；针纺织品销售；照相机及器材销售；化妆品批发；化妆品零售；个人卫生用品销售；体育用品及器材批发；体育用品及器材零售；服装服饰零售；服装服饰批发；鞋帽零售；鞋帽批发；日用品销售；日用品批发；珠宝首饰批发；珠宝首饰零售；工艺美术品及礼仪用品销售（象牙及其制品除外）；工艺美术品及收藏品批发（象牙及其制品除外）；钟表销售；眼镜销售（不含隐形眼镜）；玩具销售；办公用品销售；摩托车及零配件零售；摩托车及零配件批发；仪器仪表销售；家具销售；塑料制品销售；建筑材料销售；通讯设备销售；食品销售（仅销售预包装食品）；保健食品（预包装）销售；货物进出口；技术进出口；进出口代理；汽车零配件批发；汽车零配件零售；汽车零部件及配件制造；汽车销售；健康咨询服务（不含诊疗服务）；票务代理服务；翻译服务；第一类医疗器械销售；第二类医疗器械销售；教育咨询服务（不含涉许可审批的教育培训活动）；人力资源服务（不含职业中介活动、劳务派遣服务）。（除依法须经批准的项目外，凭营业执照依法自主开展经营活动）许可项目：第一类增值电信业务；第二类增值电信业务；网络文化经营；出版物零售；出版物批发；演出经纪；职业中介活动；广播电视节目制作经营；信息网络传播视听节目；互联网新闻信息服务；测绘服务。（依法须经批准的项目，经相关部门批准后方可开展经营活动，具体经营项目以相关部门批准文件或许可证件为准）（不得从事国家和本市产业政策禁止和限制类项目的经营活动。）\",\"regLocation\":\"北京市海淀区上地十街10号百度大厦2层\",\"gdlist\":[{\"capital\":[{\"amomon\":\"1335417.36万元\",\"paymet\":\"货币\",\"time\":\"2021-06-03\",\"percent\":\"99.5%\"}],\"name\":\"李彦宏\",\"capitalActl\":[],\"logo\":\"https://imgh.tianyancha.com/logo/human/2c89a37665fe7374a23694bad46330ba_d200x200.png\",\"alias\":\"李\",\"id\":1984012283,\"type\":2,\"hcgid\":\"1984012283-c22822\"},{\"capital\":[{\"amomon\":\"6710.64万元\",\"paymet\":\"货币\",\"time\":\"2021-06-03\",\"percent\":\"0.5%\"}],\"name\":\"崔珊珊\",\"capitalActl\":[],\"logo\":\"https://imgh.tianyancha.com/logo/human/086164804ac49f1d8c8ba0a9179017f2_d200x200.png\",\"alias\":\"崔\",\"id\":1905070872,\"type\":2,\"hcgid\":\"1905070872-c22822\"}],\"legalPersonName\":\"梁志祥\",\"creditCode\":\"91110000802100433B\",\"sxrJsonObject\":[],\"errlist\":[],\"dyJsonObject\":[],\"name\":\"北京百度网讯科技有限公司\",\"approvedTime\":\"1687622400000\",\"fromTime\":\"991670400000\",\"companyOrgType\":\"有限责任公司(自然人投资或控股)\",\"bzxrJsonObject\":[{\"caseCode\":\"(2023)渝0103执15693号\",\"partyCardNum\":\"91110000802****433B\",\"pname\":\"北京百度网讯科技有限公司\",\"execCourtName\":\"重庆市渝中区人民法院\",\"caseCreateTime\":1698854400000,\"execMoney\":\"30000\"}],\"orgNumber\":\"80210043-3\"}";
            Map<String, Object> map = JSONObject.parseObject(tycResult, Map.class);
            map.put("name", "演示数据（原北京百度网讯科技有限公司数据）");
            return R.ok(map);
        } else {
            // 香港公司、社会组织、律所、事业单位、基金会 类型的数据不支持。
            // 天眼查117接口可以支持，如果有需要请自行扩展。
            if (!keyword.endsWith("公司")) {
                throw new ServiceException("对不起，该功能暂不支持香港公司、社会组织、律所、事业单位、基金会类型的数据查询");
            }
            Map<String, Object> map = basicInfo(keyword, forceUpdate);
            return R.ok(map);
        }

    }

    private Map<String, Object> basicInfo(String keyword, String forceUpdate) {
        Map<String, Object> result = new HashMap<>();
        if (StringUtils.isEmpty(keyword)) {
            throw new ServiceException("企业名不能为空");
        }

        // 查询相对方信息
        LambdaQueryWrapper<TContractCounterpart> query = new LambdaQueryWrapper<TContractCounterpart>();
        query.eq(TContractCounterpart::getContractCounterpartName, keyword);
        TContractCounterpart partner = this.contracctCounterpartMapper.selectOne(query);
        if (partner == null) {
            throw new ServiceException("查询合作方信息失败");
        }

        boolean needUpdate = false; // 是否需要更新信用信息
        if (forceUpdate.equals("true")) {
            needUpdate = true;
        } else {
            if (partner.getLastCredit() == null) {
                needUpdate = true;
            } else {
                // 如果查询时间超过10天，更新最新数据
                Date before = DateUtils.getStepBeforeDay(new Date(), 10);
                if (before.getTime() > partner.getLastCredit().getTime()) {
                    needUpdate = true;
                }
            }
        }

        if (needUpdate) {
            // 基本信息
            String url = "ic/baseinfo/normal?keyword=" + keyword;
            JSONObject basicJsonObject = executeGet(url);
            if (basicJsonObject.containsKey("error_code")) {
                int code = basicJsonObject.getIntValue("error_code");
                if (code == 300000) {
                    throw new ServiceException("天眼查提示：经查无结果");
                } else if (code == 300001) {
                    throw new ServiceException("天眼查提示：请求失败");
                } else if (code == 300002) {
                    throw new ServiceException("天眼查提示：账号失效");
                } else if (code == 300003) {
                    throw new ServiceException("天眼查提示：账号过期");
                } else if (code == 300004) {
                    throw new ServiceException("天眼查提示：访问频率过快");
                } else if (code == 300005) {
                    throw new ServiceException("天眼查提示：无权限访问此api");
                } else if (code == 300006) {
                    throw new ServiceException("天眼查提示：余额不足");
                } else if (code == 300007) {
                    throw new ServiceException("天眼查提示：剩余次数不足");
                } else if (code == 300008) {
                    throw new ServiceException("天眼查提示：缺少必要参数");
                } else if (code == 300009) {
                    throw new ServiceException("天眼查提示：账号信息有误");
                } else if (code == 300010) {
                    throw new ServiceException("天眼查提示：URL不存在");
                } else if (code == 300011) {
                    throw new ServiceException("天眼查提示：此IP无权限访问此api");
                } else if (code == 300012) {
                    throw new ServiceException("天眼查提示：报告生成中");
                }
            }

            JSONObject basicResultValue = basicJsonObject.getJSONObject("result");

            if (basicResultValue == null) {
                throw new ServiceException("请检查公司名是否正确，没有查询到相关数据");
            }

            result.put("creditCode", basicResultValue.getString("creditCode")); // 统一社会信用代码
            result.put("name", basicResultValue.getString("name")); // 企业名称
            result.put("legalPersonName", basicResultValue.getString("legalPersonName")); // 法定代表人
            result.put("companyOrgType", basicResultValue.getString("companyOrgType")); // 类型
            result.put("estiblishTime", basicResultValue.getString("estiblishTime")); // 成立日期
            result.put("regCapital", basicResultValue.getString("regCapital")); // 注册资本
            result.put("actualCapital", basicResultValue.getString("actualCapital")); // 实缴资本
            result.put("approvedTime", basicResultValue.getString("approvedTime")); // 核准日期
            result.put("regInstitute", basicResultValue.getString("regInstitute")); // 登记机关
            result.put("regStatus", basicResultValue.getString("regStatus")); // 经营状态
            result.put("regLocation", basicResultValue.getString("regLocation")); // 住所
            result.put("businessScope", basicResultValue.getString("businessScope")); // 经营范围
            result.put("fromTime", basicResultValue.getString("fromTime")); // 营业限期自
            result.put("toTime", basicResultValue.getString("toTime")); // 营业限期至
            result.put("orgNumber", basicResultValue.getString("orgNumber")); // 组织机构代码

            // 股东
            String gdurl = "ic/holder/2.0?pageSize=20&keyword=" + keyword + "&pageNum=1";
            JSONObject gdJsonObject = executeGet(gdurl);
            getList(gdJsonObject, result, "gdlist");

            // 主要人员信息
            String zyryurl = "ic/staff/2.0?keyword=" + keyword + "&pageNum=1&pageSize=20";
            JSONObject zyryJsonObject = executeGet(zyryurl);
            getList(zyryJsonObject, result, "zyrylist");

            // 经营异常信息
            String errurl = "mr/abnormal/2.0?pageSize=20&keyword=" + keyword + "&pageNum=1";
            JSONObject errJsonObject = executeGet(errurl);
            getList(errJsonObject, result, "errlist");

            // 企业被执行人信息
            String bzxr = "jr/zhixinginfo/2.0?pageSize=20&keyword=" + keyword + "&pageNum=1";
            JSONObject bzxrJsonObject = executeGet(bzxr);
            getList(bzxrJsonObject, result, "bzxrJsonObject");

            // 企业失信人信息
            String sxrurl = "jr/dishonest/2.0?keyword=" + keyword + "&pageNum=1&pageSize=1";
            JSONObject sxrJsonObject = executeGet(sxrurl);
            getList(sxrJsonObject, result, "sxrJsonObject");

            // 违法信息
            String wfxxurl = "mr/illegalinfo/2.0?pageSize=20&keyword=" + keyword + "&pageNum=1";
            JSONObject wfxxJsonObject = executeGet(wfxxurl);
            getList(wfxxJsonObject, result, "wfxxJsonObject");

            // 企业动产抵押列表
            String dyurl = "mr/mortgageInfo/2.0?pageSize=20&keyword=" + keyword + "&pageNum=1";
            JSONObject dyJsonObject = executeGet(dyurl);
            getList(dyJsonObject, result, "dyJsonObject");

            /**
             * //分支机构信息 String fzjgurl =
             * "http://open.api.tianyancha.com/services/open/ic/branch/2.0?keyword="+keyword+"&pageNum=1&pageSize=20";
             * String fzjgResult = executeGet(fzjgurl , token); JSONObject fzjgJsonObject =
             * JSONObject.parseObject(fzjgResult); JSONObject fzjgresult = fzjgJsonObject.getJSONObject("result");
             * result.put("fzjglist" , fzjgresult.get("items"));
             **/

            // 更新相对方的数据，最后一次更新时间和查询的数据
            partner.setLastCredit(new Date());
            partner.setTycResult(JSONObject.toJSONString(result));
            partner.setCreditStatus("");

            // 判断是否有被执行
            if (result.get("bzxrJsonObject") instanceof JSONArray) {
                JSONArray array = (JSONArray)result.get("bzxrJsonObject");
                if (array.size() > 0) {
                    partner.setCreditStatus(PartnerEnums.creditStatusEnums.bzx.getCode());
                }
            }

            // 判断是否有违法
            if (result.get("wfxxJsonObject") instanceof JSONArray) {
                JSONArray array = (JSONArray)result.get("wfxxJsonObject");
                if (array.size() > 0) {
                    partner.setCreditStatus(PartnerEnums.creditStatusEnums.zdwf.getCode());
                }
            }
            if (StringUtils.isEmpty(partner.getCreditStatus())) {
                partner.setCreditStatus(PartnerEnums.creditStatusEnums.normal.getCode());
            }

            this.contracctCounterpartMapper.updateById(partner);
            result.put("updateTime", DateUtils.parseDateToStr("yyyy-MM-dd HH:mm:ss", partner.getLastCredit()));
        } else {
            result = JSONObject.parseObject(partner.getTycResult(), Map.class);
            result.put("updateTime", DateUtils.parseDateToStr("yyyy-MM-dd HH:mm:ss", partner.getLastCredit()));
        }
        return result;
    }

    protected JSONObject executeGet(String url) {
        String u = tianyanchaUrl;
        u = u + url;
        HttpRequest httpRequest = HttpUtil.createGet(u);
        httpRequest.auth(tianyanchaToken);
        HttpResponse response = httpRequest.execute();
        if (response.getStatus() != 200) {
            throw new ServiceException("读取报错" + response.getStatus() + ", " + response.body());
        }
        JSONObject jo = JSONObject.parseObject(response.body());
        return jo;
    }

    private void getList(JSONObject jo, Map<String, Object> result, String listName) {
        String erroCode = jo.getString("error_code");
        if (StringUtils.equals(erroCode, "0")) {
            JSONObject errresult = jo.getJSONObject("result");
            result.put(listName, errresult.get("items"));
        } else if (StringUtils.equals(erroCode, "300000")) {
            result.put(listName, Collections.EMPTY_LIST);
        } else {
            int code = jo.getIntValue("error_code");
            if (code == 300001) {
                throw new ServiceException("天眼查提示：请求失败");
            } else if (code == 300002) {
                throw new ServiceException("天眼查提示：账号失效");
            } else if (code == 300003) {
                throw new ServiceException("天眼查提示：账号过期");
            } else if (code == 300004) {
                throw new ServiceException("天眼查提示：访问频率过快");
            } else if (code == 300005) {
                throw new ServiceException("天眼查提示：无权限访问此api");
            } else if (code == 300006) {
                throw new ServiceException("天眼查提示：余额不足");
            } else if (code == 300007) {
                throw new ServiceException("天眼查提示：剩余次数不足");
            } else if (code == 300008) {
                throw new ServiceException("天眼查提示：缺少必要参数");
            } else if (code == 300009) {
                throw new ServiceException("天眼查提示：账号信息有误");
            } else if (code == 300010) {
                throw new ServiceException("天眼查提示：URL不存在");
            } else if (code == 300011) {
                throw new ServiceException("天眼查提示：此IP无权限访问此api");
            } else if (code == 300012) {
                throw new ServiceException("天眼查提示：报告生成中");
            }
        }
    }
}
