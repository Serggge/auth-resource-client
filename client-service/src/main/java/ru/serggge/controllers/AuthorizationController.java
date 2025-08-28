package ru.serggge.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
import ru.serggge.model.AccessToken;

@RestController
@RequiredArgsConstructor
public class AuthorizationController {

    private final WebClient webClient;

    @GetMapping("/authorized")
    public Mono<AccessToken> authorize(@RequestParam("code") String code) {
        LinkedMultiValueMap<String, String> multiPairData = new LinkedMultiValueMap<>();
        multiPairData.add("client_id", "user");
        multiPairData.add("redirect_uri", "http://localhost:8080/authorized");
        multiPairData.add("grant_type", "authorization_code");
        multiPairData.add("code", code);
            return webClient
                    .post()
                    .uri(String.join("", "/oauth2/token"))
                    .header(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_FORM_URLENCODED_VALUE)
                    .header(HttpHeaders.AUTHORIZATION, "Basic Y2xpZW50OnNlY3JldA==")
                    .body(BodyInserters.fromMultipartData(multiPairData))
                    .retrieve()
                    .bodyToMono(AccessToken.class)
                    .doOnError(error -> System.out.println("Cant recognize object: " + error.getMessage()));
    }

}