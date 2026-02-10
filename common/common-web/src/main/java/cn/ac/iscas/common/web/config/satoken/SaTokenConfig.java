package cn.ac.iscas.common.web.config.satoken;

import cn.dev33.satoken.jwt.StpLogicJwtForMixin;
import cn.dev33.satoken.jwt.StpLogicJwtForSimple;
import cn.dev33.satoken.jwt.StpLogicJwtForStateless;
import cn.dev33.satoken.stp.StpLogic;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 *
 * @version 1.0
 * @author zhuquanwen
 * @date 2026/2/10 10:07
 */
@Configuration
public class SaTokenConfig {
    @Bean
    @ConditionalOnProperty(prefix = "sa-token", name = "is-jwt", havingValue = "true")
    public StpLogic stpLogic() {
        return new StpLogicJwtForSimple();
//        return new StpLogicJwtForMixin();
//        return new StpLogicJwtForStateless();

        //注入不同模式会让框架具有不同的行为策略，以下是三种模式的差异点（为方便叙述，以下比较以同时引入 jwt 与 Redis 作为前提）：
        //
        //功能点	Simple 简单模式	Mixin 混入模式	Stateless 无状态模式
        //Token风格	jwt风格	jwt风格	jwt风格
        //登录数据存储	Redis中存储	Token中存储	Token中存储
        //Session存储	Redis中存储	Redis中存储	无Session
        //注销下线	前后端双清数据	前后端双清数据	前端清除数据
        //踢人下线API	支持	不支持	不支持
        //顶人下线API	支持	不支持	不支持
        //登录认证	支持	支持	支持
        //角色认证	支持	支持	支持
        //权限认证	支持	支持	支持
        //timeout 有效期	支持	支持	支持
        //active-timeout 有效期	支持	支持	不支持
        //id反查Token	支持	支持	不支持
        //会话管理	支持	部分支持	不支持
        //注解鉴权	支持	支持	支持
        //路由拦截鉴权	支持	支持	支持
        //账号封禁	支持	支持	不支持
        //身份切换	支持	支持	支持
        //二级认证	支持	支持	支持

    }
}
