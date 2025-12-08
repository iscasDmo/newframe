package cn.ac.iscas.common.mybatis.toolkit;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.springframework.aop.framework.AopProxyUtils;
import org.springframework.beans.BeansException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Component;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Map;

/**
 *
 * @author zhuquanwen
 * @date 2025/12/4 16:52
 */
@Component
public class MapperUtils implements ApplicationContextAware {
    private static ApplicationContext applicationContext;

    public static <T> BaseMapper<T> getMapper(Class<T> entityClass) {
        // 获取 Spring 容器中所有 BaseMapper 类型的 Bean
        Map<String, BaseMapper> mapperMap = applicationContext.getBeansOfType(BaseMapper.class);

        for (BaseMapper<?> mapper : mapperMap.values()) {
            // 解析 BaseMapper 的泛型参数（实体类）
            Class<?> entityType = getMapperEntityType(AopProxyUtils.ultimateTargetClass(mapper).getInterfaces()[0]);
            // 匹配实体类
            if (entityType != null && entityType.equals(entityClass)) {
                return (BaseMapper<T>) mapper;
            }
        }
        throw new RuntimeException("未找到实体类[" + entityClass.getName() + "]对应的 Mapper");
    }

    /**
     * 解析 Mapper 接口对应的实体类类型（核心：纯 JDK 反射）
     * @param mapperClass Mapper 代理类/接口 Class
     * @return 实体类 Class
     */
    private static Class<?> getMapperEntityType(Class<?> mapperClass) {
        Type[] genericInterfaces = mapperClass.getGenericInterfaces();
        for (Type genericInterface : genericInterfaces) {
            if (genericInterface instanceof ParameterizedType parameterizedType) {
                Type rawType = parameterizedType.getRawType();
                if (rawType instanceof Class<?> && BaseMapper.class.isAssignableFrom((Class<?>) rawType)) {
                    Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                    if (actualTypeArguments.length > 0 && actualTypeArguments[0] instanceof Class<?>) {
                        return (Class<?>) actualTypeArguments[0];
                    }
                }
            }
        }
        // 如果是代理类（如 CGLIB/JDK 动态代理），递归获取原始类
        Class<?> superClass = mapperClass.getSuperclass();
        if (superClass != null && superClass != Object.class) {
            return getMapperEntityType(superClass);
        }
        return null;
    }

    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
        MapperUtils.applicationContext = applicationContext;
    }



}
