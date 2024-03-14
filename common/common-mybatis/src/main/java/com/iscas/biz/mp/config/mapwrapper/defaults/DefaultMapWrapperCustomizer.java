package com.iscas.biz.mp.config.mapwrapper.defaults;

import com.iscas.biz.mp.config.db.SqlSessionFactoryCustomizer;
import org.apache.ibatis.session.Configuration;
import org.springframework.beans.factory.FactoryBean;

/**
 * @author zhuquanwen
 * @version 1.0
 * @date 2023/12/12 8:53
 */
public class DefaultMapWrapperCustomizer implements SqlSessionFactoryCustomizer {
    @Override
    public void customize(Configuration configuration, FactoryBean sessionFactory) {
        // 默认不做处理
    }
}
