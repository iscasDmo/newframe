package com.iscas.biz.mp.config.mapwrapper.lowercase;

import com.iscas.biz.mp.config.db.SqlSessionFactoryCustomizer;
import org.apache.ibatis.session.Configuration;
import org.springframework.beans.factory.FactoryBean;

/**
 * @author zhuquanwen
 * @version 1.0
 * @date 2023/12/12 8:54
 */
public class LowercaseMapWrapperCustomizer implements SqlSessionFactoryCustomizer {
    @Override
    public void customize(Configuration configuration, FactoryBean sessionFactory) {
        configuration.setObjectWrapperFactory(new LowercaseMapWrapperFactory());
    }
}
