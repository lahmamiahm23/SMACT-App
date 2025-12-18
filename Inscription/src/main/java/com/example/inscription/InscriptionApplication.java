package com.example.inscription;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients(basePackages = "com.example.inscription.helper.openfeign")
public class InscriptionApplication {

    public static void main(String[] args) {
        SpringApplication.run(InscriptionApplication.class, args);
    }
}
