package com.example.Tiliproject.Securityy;



import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.oauth2.client.registration.ClientRegistration;
import org.springframework.security.oauth2.client.registration.ClientRegistrationRepository;
import org.springframework.security.oauth2.client.web.DefaultOAuth2AuthorizationRequestResolver;
import org.springframework.security.oauth2.client.web.OAuth2AuthorizationRequestResolver;
import org.springframework.security.oauth2.core.AuthorizationGrantType;
import org.springframework.web.reactive.function.client.WebClient;

import jakarta.annotation.PostConstruct;

@Configuration
public class OAuth2Config {

    @Value("${spring.security.oauth2.client.registration.youtube.client-id}")
    private String clientId;

    @Value("${spring.security.oauth2.client.registration.youtube.client-secret}")
    private String clientSecret;

    @Bean
    public OAuth2AuthorizationRequestResolver youtubeAuthorizationRequestResolver(
            ClientRegistrationRepository clientRegistrationRepository) {
        return new DefaultOAuth2AuthorizationRequestResolver(
                clientRegistrationRepository,
                "http://localhost:8080");
    }


    @Bean
    public WebClient webClient() {
      return WebClient.create("http://localhost:8080");
    }

    @Bean
    public ClientRegistrationRepository youtubeClientRegistrationRepository() {
        return new ClientRegistrationRepository() {
            @Override
            public ClientRegistration findByRegistrationId(String registrationId) {
                return youtubeClientRegistration();
            }
        };
    }

    @Bean
    public ClientRegistration youtubeClientRegistration() {
        return ClientRegistration.withRegistrationId("youtube")
                .clientId(clientId)
                .clientSecret(clientSecret)
                .clientAuthenticationMethod(ClientAuthenticationMethod.BASIC)
                .authorizationGrantType(AuthorizationGrantType.AUTHORIZATION_CODE)
                .redirectUriTemplate("http://localhost:8080/ajoutercour")

                /*.redirectUriTemplate("http://localhost:8080/oauth2/code/{registrationId}")*/
                .scope("https://www.googleapis.com/auth/youtube.upload")
                .authorizationUri("http://localhost:8080/ajoutercour")
                .tokenUri("http://localhost:8080/ajoutercour")
                .userInfoUri("http://localhost:8080/ajoutercour")
                .userNameAttributeName("id")
                .clientName("YouTube")
                .build();
    }
    

    @PostConstruct
    public void init() {
        System.out.println("clientId: " + clientId);
        System.out.println("clientSecret: " + clientSecret);
    }


    @Bean
    public WebClient getWebClient() {
        return WebClient.builder().build();
    }


}
