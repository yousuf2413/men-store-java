package com.store.auth.dto;

public record RefreshTokenResponse (
        String accessToken,
        String refreshToken
) {

}