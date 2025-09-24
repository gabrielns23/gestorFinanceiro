package com.example.gestao_financeira.dtos.auth;

public class AuthResponseDTO {
    
    private String accessToken;

    private Long expiresIn;

    public AuthResponseDTO(String accessToken, Long expiresIn){
        this.accessToken = accessToken;
        this.expiresIn = expiresIn;
    }

    public String getAccessToken() {
        return accessToken;
    }

    public Long getExpiresIn() {
        return expiresIn;
    }

    
}
