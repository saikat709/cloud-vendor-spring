package com.vendor.cloud.api;

import org.springframework.beans.factory.config.ConfigurableListableBeanFactory;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.ObjectPostProcessor;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfiguration;

//@Configuration
//@EnableWebSecurity
public class ApplicationConfiguration extends WebSecurityConfiguration {

    @Override
    public void setFilterChainProxySecurityConfigurer(
            ObjectPostProcessor<Object> objectPostProcessor,
            ConfigurableListableBeanFactory beanFactory) throws Exception {
        super.setFilterChainProxySecurityConfigurer(objectPostProcessor, beanFactory);
    }
}
