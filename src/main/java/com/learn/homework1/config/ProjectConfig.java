package com.learn.homework1.config;

import com.learn.homework1.model.LoggingAspect;
import com.learn.homework1.model.SecurityAspect;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@Configuration
@ComponentScan(basePackages = "com.learn.homework1.service")
@EnableAspectJAutoProxy
public class ProjectConfig {
    @Bean
    public LoggingAspect loggingAspect() {
        return new LoggingAspect();
    }
    @Bean
    public SecurityAspect securityAspect() {
        return new SecurityAspect();
    }
}

}
