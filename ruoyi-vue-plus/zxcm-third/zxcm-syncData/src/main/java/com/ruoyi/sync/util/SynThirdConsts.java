package com.ruoyi.sync.util;

public class SynThirdConsts {
    /**
     *钉钉到本地
     */
    public static final String SYNC_DINGTOLOCAL = "ding_to_local";
    
    /**
     * 第三方类型钉钉
     */
    public static final String THIRD_TYPE_DING = "1";
    
    
    /**
     * 数据类型(1:组织(公司与部门);2:用户)
     */
    public static final String DATA_TYPE_ORG = "1";
    public static final String DATA_TYPE_USER = "2";

    /**
     * 对象操作类型(add:创建;upd:修改)
     */
    public static final String OBJECT_OP_ADD = "add";
    public static final String OBJECT_OP_UPD = "upd";

    /**
     * 同步状态值(0:未同步;1:同步成功;2:同步失败)
     */
    public static final Integer SYN_STATE_NO = 0;
    public static final Integer SYN_STATE_OK = 1;
    public static final Integer SYN_STATE_FAIL = 2;

    /**
     * 钉钉的部门根节点ID
     */
    public static Long DING_ROOT_DEPT_ID =1L;
    public static Long LOCAL_ROOT_DEPT_ID = 100L;
    
    /**
     * 同步用户的默认角色
     */
    public static Long ROLE_DEFAULT_ID = 1578577052393926658L; //普通用户
    public static Long ROLE_DEPT_MANAGER = 1682322279604002818L; //部门负责人
}
