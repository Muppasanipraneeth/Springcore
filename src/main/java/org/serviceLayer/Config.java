package org.serviceLayer;

import org.Doa.Password;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Config {
    public Config() {
        System.out.println("Config bean is created");
    }

    @Bean
    public String CreatePassWord() {
        Password pass=new Password("praneeth");

        return   pass.CreatePassword("praneeth");
    }
}
