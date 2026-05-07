package com.lms.careermnds;

import jakarta.annotation.PostConstruct;
import org.slf4j.LoggerFactory;
import org.springframework.boot.logging.LogLevel;
import org.springframework.boot.logging.LoggingSystem;
import org.springframework.context.annotation.Configuration;

@Configuration
public class LoggingConfiguration {

//    @PostConstruct
//    public void configureLogLevel() {
//        LoggingSystem ls = LoggingSystem.get(LoggingSystem.class.getClassLoader());
//        ls.setLogLevel(LoggingSystem.ROOT_LOGGER_NAME, LogLevel.DEBUG);
//    }
}
