package br.com.ecomel.dto.response;

public record JwtAuthenticationResponse(
    String accessToken,
    String tokenType
) {
    public JwtAuthenticationResponse(String accessToken) {
        this(accessToken, "Bearer");
    }
}

