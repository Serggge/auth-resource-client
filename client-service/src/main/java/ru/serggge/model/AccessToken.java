package ru.serggge.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AccessToken {
    private String access_token;
    private String scope;
    private String id_token;
    private String token_type;
    private int expires_in;
}
