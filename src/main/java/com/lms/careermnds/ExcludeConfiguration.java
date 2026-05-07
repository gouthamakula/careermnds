package com.lms.careermnds;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ExcludeConfiguration {

    @Bean
    public TestBean getTestBean() {
        return new TestBean();
    }

}
