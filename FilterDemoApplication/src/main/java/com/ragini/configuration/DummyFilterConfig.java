package com.ragini.configuration;


import com.ragini.filter.DummyFilter;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DummyFilterConfig {


    @Bean
    public FilterRegistrationBean<DummyFilter> getDummyFilterBean(){

        FilterRegistrationBean<DummyFilter> registrationBean = new FilterRegistrationBean<>();

        registrationBean.setFilter(new DummyFilter());

//        registrationBean.setOrder(1);
        registrationBean.addUrlPatterns("/api/*");

        return registrationBean ;
    }
}
