package com.skydevelops.baksokalijogo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import com.skydevelops.baksokalijogo.security.jwt.JwtProperties;

@SpringBootApplication
@EnableConfigurationProperties(JwtProperties.class)
public class BaksoKalijogoApplication {

    public static void main(String[] args) {
        SpringApplication.run(BaksoKalijogoApplication.class, args);
    }

}
