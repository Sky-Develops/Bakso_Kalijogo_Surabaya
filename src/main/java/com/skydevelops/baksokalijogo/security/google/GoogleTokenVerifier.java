package com.skydevelops.baksokalijogo.security.google;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

/**
 * Verifies Google ID Token by calling Google's token info endpoint.
 * This is the stateless approach: frontend sends ID Token, backend verifies it.
 *
 * Production-grade alternative: use Google API Client Library for Java.
 */
@Slf4j
@Component
public class GoogleTokenVerifier {

    private static final String GOOGLE_TOKEN_INFO_URL =
            "https://oauth2.googleapis.com/tokeninfo?id_token=";

    @Value("${spring.security.oauth2.client.registration.google.client-id:}")
    private String expectedClientId;

    private final RestTemplate restTemplate = new RestTemplate();

    public GoogleUserInfo verify(String idToken) {
        try {
            String url = GOOGLE_TOKEN_INFO_URL + idToken;
            GoogleTokenInfoResponse response = restTemplate.getForObject(url, GoogleTokenInfoResponse.class);

            if (response == null) {
                throw new IllegalArgumentException("Failed to verify Google ID Token: empty response");
            }

            // Validate audience (aud) matches our Client ID if configured
            if (expectedClientId != null && !expectedClientId.isBlank()
                    && !expectedClientId.equals(response.getAud())) {
                throw new IllegalArgumentException("Google ID Token audience mismatch");
            }

            return GoogleUserInfo.builder()
                    .googleId(response.getSub())
                    .email(response.getEmail())
                    .name(response.getName())
                    .pictureUrl(response.getPicture())
                    .emailVerified("true".equalsIgnoreCase(response.getEmailVerified()))
                    .build();

        } catch (Exception e) {
            log.error("Google token verification failed: {}", e.getMessage());
            throw new IllegalArgumentException("Invalid Google ID Token: " + e.getMessage());
        }
    }

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    private static class GoogleTokenInfoResponse {
        private String sub;
        private String email;
        private String name;
        private String picture;
        private String aud;

        @JsonProperty("email_verified")
        private String emailVerified;
    }

    @Getter
    @lombok.Builder
    public static class GoogleUserInfo {
        private final String googleId;
        private final String email;
        private final String name;
        private final String pictureUrl;
        private final boolean emailVerified;
    }
}
