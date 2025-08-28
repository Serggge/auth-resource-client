package ru.serggge.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.security.oauth2.client.OAuth2AuthorizeRequest;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClient;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClientManager;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.serggge.dto.TokenResponse;

@RestController
@RequiredArgsConstructor
public class TokenController {

    private final OAuth2AuthorizedClientManager clientManager;

    @GetMapping("/token")
    public OAuth2AuthorizedClient token() {
        OAuth2AuthorizeRequest request = OAuth2AuthorizeRequest
                .withClientRegistrationId("1")
                .principal("client3")
                .build();

        OAuth2AuthorizedClient client = clientManager.authorize(request);
        assert client != null;
//        String accessToken = client.getAccessToken()
//                                   .getTokenValue();
//        String refreshToken = client.getRefreshToken()
//                                  .getTokenValue();
//        return new TokenResponse(accessToken, refreshToken);
        return client;
    }

}
