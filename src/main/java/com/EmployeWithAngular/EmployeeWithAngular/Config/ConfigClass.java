package com.EmployeWithAngular.EmployeeWithAngular.Config;

import com.EmployeWithAngular.EmployeeWithAngular.Service.MyService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ConfigClass {

    @Bean(initMethod = "init")
     public MyService myService(){
    return new MyService();
   }

}
