package com.samsung.mes.auth;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class LoginResponse {
    private String accessToken;
    private String tokenType; // "Bearer"
    private String role;      // 선택
}
