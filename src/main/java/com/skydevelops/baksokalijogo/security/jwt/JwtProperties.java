package com.skydevelops.baksokalijogo.security.jwt;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Getter
@Setter
@Component
@ConfigurationProperties(prefix = "app.jwt")
public class JwtProperties {

    private String secret;
    private long expirationMs = 900000L;           // 15 minutes default
    private long refreshExpirationMs = 604800000L; // 7 days default
}
