package com.eurekaserverlibrary;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class EurekaServerLibraryApplication {

    public static void main(String[] args) {
        SpringApplication.run(EurekaServerLibraryApplication.class, args);
    }

}
