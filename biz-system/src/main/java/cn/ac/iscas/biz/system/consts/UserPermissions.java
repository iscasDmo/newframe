package cn.ac.iscas.biz.system.consts;

/**
 *
 * @version 1.0
 * @author zhuquanwen
 * @date 2026/2/10 14:05
 */

public class UserPermissions {

    public static String DEFAULT_PRIVATE_KEY_STRING = "MIIBVAIBADANBgkqhkiG9w0BAQEFAASCAT4wggE6AgEAAkEAnijqyfhag+ZuzsNH2YZDO65RAz16tBNU+nDEjMHQRNiTIp987T3updVEsDoo+ZpX7+yJZ7BHu+l9hiNZqPDkqQIDAQABAkBgErbczRIewWFaE+GXTymUHUV01Gmu7XdXUhzy6+CZkIcEnyTpUgPilGUydiIyeiY8usvWKGjFWxLoKeJDY1wBAiEA5M9uqc9XpL5uitLWHiiq7pRxhnJb/B+wZyHqLVhCLekCIQCw9D/Fsx7vHRgymWYExHvCka7w5SyWUmNzQOOKjZUIwQIhAMqbo7JaF5GZzui+qTsrZ7C7YYtb2Hf414t7TJG6hV+BAiBXuZ7r+fL6A+h9HUNQVcAtI2AhGNxT4aBgAOlNRQd/gQIgCGqaZsOdnL9624SI1DwhBt4x24q3350pWwzgfl4Kbbo=";

    public static String PRIVATE_KEY_ENV_KEY = "user.permissions.private-key";

    /**
     * 超级管理员角色标识
     */
    public static final String ROLE_CODE_SUPER_ADMIN = "role:super-admin";

    /**
     * 超级管理员角色名称
     */
    public static final String ROLE_NAME_SUPER_ADMIN = "超级管理员";

    /**
     * 超级管理员用户名
     * */
    public static final String USER_NAME_ADMIN = "admin";

    /**
     * 超级管理员初始密码(admin)
     * */
    public static final String USER_PWD_ADMIN = "ENC(AsA2nfBYZKf3wiAdkxA/tn7BnMwUmfCPADLuHVM8hqV0PQFrpQfe9XK5hrnK4MVYqXUOaF9xpjz0JDdcnZtWFA==)";

    /**
     * 普通用户初始密码(123456)
     * */
    public static final String USER_NORMAL_PWD_ADMIN = "ENC(guq3+hCPtjCZINxphyyEgjLOMbGTQyo5GeX7l+gp0BZ7wNcTnSSWKKefs37AgcwHxd6zmrib9iIlCzK/xTGjWA==)";

    /**
     * 权限缓存前缀
     * */
    public static final String CACHE_PREFIX_PERMISSIONS = "permission";

    /**
     * 角色缓存前缀
     * */
    public static final String CACHE_PREFIX_ROLE = "role";
}
