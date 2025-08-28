package ru.serggge.config.test;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.security.oauth2.core.AuthorizationGrantType;
import org.springframework.security.oauth2.core.ClientAuthenticationMethod;
import org.springframework.security.oauth2.core.oidc.OidcScopes;
import org.springframework.security.oauth2.server.authorization.client.InMemoryRegisteredClientRepository;
import org.springframework.security.oauth2.server.authorization.client.RegisteredClient;
import org.springframework.security.oauth2.server.authorization.client.RegisteredClientRepository;
import org.springframework.security.oauth2.server.authorization.settings.ClientSettings;
import org.springframework.security.oauth2.server.authorization.settings.OAuth2TokenFormat;
import org.springframework.security.oauth2.server.authorization.settings.TokenSettings;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.time.Duration;
import java.util.Base64;
import java.util.UUID;

@Configuration
@Profile("test")
public class _ClientManagementConfig {

    @Bean
    public RegisteredClientRepository registeredClientRepository() {
        RegisteredClient authorizationCodeFlow = RegisteredClient.withId(UUID.randomUUID().toString())
                                                                 .clientId("client")
                                                                 .clientSecret("secret")
                                                                 .clientAuthenticationMethod(ClientAuthenticationMethod.CLIENT_SECRET_BASIC)
                                                                 .authorizationGrantType(AuthorizationGrantType.AUTHORIZATION_CODE)
                                                                 .redirectUri("http://localhost:7070/home")
                                                                 .scope(OidcScopes.OPENID)
                                                                 .clientSettings(ClientSettings.builder()
                                                                                               .requireProofKey(false)
                                                                                               .build())
                                                                 .build();

        RegisteredClient clientCredentialsFlow = RegisteredClient.withId(UUID.randomUUID()
                                                                        .toString())
                                                            .clientId("resource_server")
                                                            .clientSecret("secret")
                                                            .clientAuthenticationMethod(ClientAuthenticationMethod.CLIENT_SECRET_BASIC)
                                                            .authorizationGrantType(AuthorizationGrantType.CLIENT_CREDENTIALS)
                                                            .tokenSettings(TokenSettings.builder()
                                                                                        .accessTokenFormat(OAuth2TokenFormat.REFERENCE)
                                                                                        .accessTokenTimeToLive(Duration.ofHours(12))
                                                                                        .build())
                                                            .scope("CUSTOM")
                                                            .build();

        return new InMemoryRegisteredClientRepository(authorizationCodeFlow, clientCredentialsFlow);
    }

    public String generatePKCE() throws NoSuchAlgorithmException {
        SecureRandom secureRandom = new SecureRandom();
        byte [] code = new byte[32];
        secureRandom.nextBytes(code);

        String verifier = Base64.getUrlEncoder()
                                    .withoutPadding()
                                    .encodeToString(code);

        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte [] digested = messageDigest.digest(verifier.getBytes());

        String codeChallenge = Base64.getUrlEncoder()
                                     .withoutPadding()
                                     .encodeToString(digested);
        return codeChallenge;
    }
}
