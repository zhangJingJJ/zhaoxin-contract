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

package com.ruoyi.conf.util;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Map;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.TypeReference;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.alibaba.fastjson.serializer.SimplePropertyPreFilter;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.contract.domain.vo.ContractDraftVo;

public class JsonUtil {

    /**
     * list转成JSONField
     * 
     * @param lists
     * @return
     */
    public static List listToJsonfield(List lists) {
        // 空的也显示
        String jsonStr = JSONArray.toJSONString(lists, SerializerFeature.WriteMapNullValue);
        // 空的不显示
        List list = JSONArray.parseObject(jsonStr, List.class);
        return list;
    }

    /**
     * 对象转成Map
     * 
     * @param object
     * @return
     */
    public static Map<String, Object> entityToMap(Object object) {
        String jsonStr = JSONObject.toJSONString(object);
        Map<String, Object> map = JSONObject.parseObject(jsonStr, new TypeReference<Map<String, Object>>() {});
        return map;
    }

    public static Map<String, String> entityToMaps(Object object) {
        String jsonStr = JSONObject.toJSONString(object);
        Map<String, String> map = JSONObject.parseObject(jsonStr, new TypeReference<Map<String, String>>() {});
        return map;
    }

    /**
     * String转成Map
     * 
     * @param object
     * @return
     */
    public static Map<String, Object> stringToMap(String object) {
        Map<String, Object> map = JSONObject.parseObject(object, new TypeReference<Map<String, Object>>() {});
        return map;
    }

    /**
     * 功能描述：把JSON数据转换成指定的java对象
     * 
     * @param jsonData JSON数据
     * @param clazz 指定的java对象
     * @return 指定的java对象
     */
    public static <T> T getJsonToBean(String jsonData, Class<T> clazz) {
        return JSON.parseObject(jsonData, clazz);
    }

    /**
     * 功能描述：把JSON数据转换成JSONArray数据
     * 
     * @param json
     * @return
     */
    public static JSONArray getJsonToJsonArray(String json) {
        return JSONArray.parseArray(json);
    }

    /**
     * 功能描述：把List数据转换成JSONArray数据
     * 
     * @param list
     * @param <T>
     * @return
     */
    public static <T> JSONArray getListToJsonArray(List<T> list) {
        return JSONArray.parseArray(JsonUtil.getObjectToString(list));
    }

    /**
     * 功能描述：把java对象转换成JSON数据
     * 
     * @param object java对象
     * @return JSON数据
     */
    public static String getObjectToString(Object object) {
        return JSON.toJSONString(object, SerializerFeature.WriteMapNullValue);
    }

    /**
     * 功能描述：把java对象转换成JSON数据,时间格式化
     * 
     * @param object java对象
     * @return JSON数据
     */
    public static String getObjectToStringDateFormat(Object object, String dateFormat) {
        return JSON.toJSONStringWithDateFormat(object, dateFormat, SerializerFeature.WriteMapNullValue);
    }

    /**
     * 功能描述：把JSON数据转换成指定的java对象
     * 
     * @param dto dto对象
     * @param clazz 指定的java对象
     * @return 指定的java对象
     */
    public static <T> T getJsonToBeanEx(Object dto, Class<T> clazz) throws ServiceException {
        if (dto == null) {
            throw new ServiceException("此条数据不存在");
        }
        SimplePropertyPreFilter filter;
        return JSON.parseObject(getObjectToString(dto), clazz);
    }

    /**
     * 功能描述：把JSON数据转换成指定的java对象列表
     * 
     * @param jsonData JSON数据
     * @param clazz 指定的java对象
     * @return List<T>
     */
    public static <T> List<T> getJsonToList(String jsonData, Class<T> clazz) {
        return JSON.parseArray(jsonData, clazz);
    }

    /**
     * 功能描述：把JSON数据转换成较为复杂的List<Map<String, Object>>
     * 
     * @param jsonData JSON数据
     * @return List<Map<String, Object>>
     */
    public static List<Map<String, Object>> getJsonToListMap(String jsonData) {
        return JSON.parseObject(jsonData, new TypeReference<List<Map<String, Object>>>() {});
    }

    /**
     * 功能描述：把JSONArray数据转换成较为复杂的List<Map<String, Object>>
     * 
     * @param jsonArray JSONArray数据
     * @return List<Map<String, Object>>
     */
    public static List<Map<String, Object>> getJsonToList(JSONArray jsonArray) {
        return JSON.parseObject(JSON.toJSONString(jsonArray), new TypeReference<List<Map<String, Object>>>() {});
    }

    /**
     * 功能描述：把JSON数据转换成指定的java对象
     * 
     * @param dto dto对象
     * @param clazz 指定的java对象
     * @return 指定的java对象
     */
    public static <T> T getJsonToBean(Object dto, Class<T> clazz) {
        return JSON.parseObject(getObjectToString(dto), clazz);
    }

    /**
     * 功能描述：把JSON数据转换成指定的java对象列表
     * 
     * @param dto dto对象
     * @param clazz 指定的java对象
     * @return List<T>
     */
    public static <T> List<T> getJsonToList(Object dto, Class<T> clazz) {
        return JSON.parseArray(getObjectToString(dto), clazz);
    }

    public static String toStringWithInclude(Object object, String... includeField) {
        if (includeField != null) {
            SimplePropertyPreFilter filter = new SimplePropertyPreFilter();
            filter.getIncludes().addAll(Arrays.asList(includeField));
            return JSON.toJSONString(object, filter, SerializerFeature.WriteMapNullValue,
                SerializerFeature.WriteDateUseDateFormat);
        }
        return getObjectToString(object);
    }

    public static String toStringWithExclude(Object object, String... excludeField) {
        if (excludeField != null) {
            SimplePropertyPreFilter filter = new SimplePropertyPreFilter();
            filter.getExcludes().addAll(Arrays.asList(excludeField));
            return JSON.toJSONString(object, filter, SerializerFeature.WriteMapNullValue,
                SerializerFeature.WriteDateUseDateFormat);
        }
        return getObjectToString(object);
    }

    public static String toStringTableInfoExclude(TableDataInfo<?> tableDataInfo, Class clazz, String... excludeField) {
        if (excludeField != null && tableDataInfo != null && tableDataInfo.getTotal() > 0) {
            ComplexPropertyPreFilter filter = new ComplexPropertyPreFilter();
            filter.getExcludes().put(clazz, excludeField);
            return JSON.toJSONString(tableDataInfo, filter, SerializerFeature.WriteMapNullValue,
                SerializerFeature.WriteDateUseDateFormat);
        }
        return getObjectToString(tableDataInfo);
    }

    public static String toStringTableInfoInclude(TableDataInfo<?> tableDataInfo, Class clazz, String... includeField) {
        if (includeField != null && tableDataInfo != null && tableDataInfo.getTotal() > 0) {
            ComplexPropertyPreFilter filter = new ComplexPropertyPreFilter();
            filter.getIncludes().put(TableDataInfo.class, new String[] {"code", "msg", "rows", "total"});
            filter.getIncludes().put(clazz, includeField);
            return JSON.toJSONString(tableDataInfo, filter, SerializerFeature.WriteMapNullValue,
                SerializerFeature.WriteDateUseDateFormat);
        }
        return getObjectToString(tableDataInfo);
    }
}
