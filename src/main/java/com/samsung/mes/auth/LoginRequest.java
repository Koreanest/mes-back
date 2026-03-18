package com.samsung.mes.auth;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class LoginRequest {
    private String email;      // 또는 username
    private String password;
}
