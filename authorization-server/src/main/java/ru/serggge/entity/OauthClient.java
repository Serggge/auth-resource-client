package ru.serggge.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;
import java.time.Instant;

@Entity
@Table(name = "oauth_clients")
@NoArgsConstructor
@Builder
@AllArgsConstructor
public class OauthClient {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    @Column(name = "client_id")
    private String clientId;
    @Column(name = "client_id_issued_at")
    private Instant clientIdIssuedAt;
    @Column(name = "client_secret")
    private String clientSecret;
    @Column(name = "client_secret_expires_at")
    private Instant clientSecretExpiresAt;
    @Column(name = "client_name")
    private String clientName;
    @Column(name = "client_authentication_methods")
    private String ClientAuthenticationMethods;
    @Column(name = "authorization_grant_types")
    private String authorizationGrantTypes;
    @Column(name = "redirect_uris")
    private String redirectUris;
    private String scopes;
    @Column(name = "client_settings")
    private String clientSettings;
    @Column(name = "token_settings")
    private String tokenSettings;

}
