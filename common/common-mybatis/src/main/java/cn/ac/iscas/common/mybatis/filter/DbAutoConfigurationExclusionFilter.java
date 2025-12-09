package cn.ac.iscas.common.mybatis.filter;

import cn.ac.iscas.common.mybatis.config.enable.EnableQuartz;
import cn.hutool.core.collection.CollectionUtil;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.BeanFactoryAware;
import org.springframework.beans.factory.support.DefaultListableBeanFactory;
import org.springframework.boot.autoconfigure.AutoConfigurationImportFilter;
import org.springframework.boot.autoconfigure.AutoConfigurationMetadata;
import org.springframework.boot.autoconfigure.quartz.QuartzAutoConfiguration;

import java.util.Map;

/**
 *
 * @author zhuquanwen
 * @date 2025/12/8 17:11
 */

public class DbAutoConfigurationExclusionFilter implements AutoConfigurationImportFilter, BeanFactoryAware {
    private BeanFactory beanFactory;

    @Override
    public boolean[] match(String[] autoConfigurationClasses, AutoConfigurationMetadata autoConfigurationMetadata) {
        boolean[] matches = new boolean[autoConfigurationClasses.length];
        for (int i = 0; i < matches.length; i++) {
            if (QuartzAutoConfiguration.class.getName().equals(autoConfigurationClasses[i])) {
                try {
                    DefaultListableBeanFactory defaultListableBeanFactory = (DefaultListableBeanFactory) beanFactory;
                    Map<String, Object> beansWithAnnotation = defaultListableBeanFactory.getBeansWithAnnotation(EnableQuartz.class);
                    matches[i] = CollectionUtil.isNotEmpty(beansWithAnnotation);
                } catch (Exception e) {
                    System.err.println("查找EnableQuartz注解出错");
                    matches[i] = true;
                }
            }
            matches[i] = true;
        }
        return matches;
    }

    @Override
    public void setBeanFactory(BeanFactory beanFactory) throws BeansException {
        this.beanFactory = beanFactory;
    }
}
