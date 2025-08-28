package ru.serggge.config;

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
import org.springframework.security.oauth2.server.authorization.settings.TokenSettings;

import java.time.Duration;
import java.util.UUID;

@Configuration
@Profile("dev")
public class ClientManagementConfig {

    @Bean
    public RegisteredClientRepository registeredClientRepository() {
        RegisteredClient client1 = RegisteredClient.withId("1")
                                                   .clientId("client")
                                                   .clientSecret("{noop}secret")
                                                   .clientAuthenticationMethod(ClientAuthenticationMethod.CLIENT_SECRET_BASIC)
                                                   .authorizationGrantType(AuthorizationGrantType.AUTHORIZATION_CODE)
                                                   .authorizationGrantType(AuthorizationGrantType.REFRESH_TOKEN)
                                                   .redirectUri("http://localhost:8080/authorized")
                                                   .scope(OidcScopes.OPENID)
                                                   .clientSettings(ClientSettings.builder()
                                                                                 .requireProofKey(false)
                                                                                 .build())
                                                   .build();

        RegisteredClient client2 = RegisteredClient.withId(UUID.randomUUID()
                                                               .toString())
                                                   .clientId("client2")
                                                   .clientSecret("{noop}secret2")
                                                   .clientAuthenticationMethod(ClientAuthenticationMethod.CLIENT_SECRET_BASIC)
                                                   .authorizationGrantType(AuthorizationGrantType.CLIENT_CREDENTIALS)
                                                   .authorizationGrantType(AuthorizationGrantType.REFRESH_TOKEN)
                                                   .tokenSettings(TokenSettings.builder()
                                                                               .accessTokenTimeToLive(Duration.ofHours(1))
                                                                               .build())
                                                   .scope("GATEWAY")
                                                   .build();
        RegisteredClient client3 = RegisteredClient.withId(UUID.randomUUID()
                                                               .toString())
                                                   .clientId("client3")
                                                   .clientSecret("{noop}secret3")
                                                   .authorizationGrantType(AuthorizationGrantType.CLIENT_CREDENTIALS)
                                                   .clientAuthenticationMethod(ClientAuthenticationMethod.CLIENT_SECRET_BASIC)
                                                   .authorizationGrantType(AuthorizationGrantType.REFRESH_TOKEN)
                                                   .tokenSettings(TokenSettings.builder()
                                                                               .accessTokenTimeToLive(Duration.ofHours(1))
                                                                               .reuseRefreshTokens(true)
                                                                               .build())
                                                   .scope(OidcScopes.OPENID)
                                                   .build();

        return new InMemoryRegisteredClientRepository(client1, client2, client3);
    }
}
