package com.samsung.mes.auth;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.samsung.mes.member.Member;
import com.samsung.mes.member.MemberRepository;
import com.samsung.mes.security.JwtUtil;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final MemberRepository memberRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public LoginResponse login(LoginRequest req) {

        Member member = memberRepository.findByEmail(req.getEmail())
                .orElseThrow(() -> new RuntimeException("존재하지 않는 계정"));

        if (!passwordEncoder.matches(req.getPassword(), member.getPassword())) {
            throw new RuntimeException("비밀번호가 일치하지 않음");
        }

        // ✅ Member에 role 컬럼이 아직 없으니, 일단 기본값 고정(나중에 5단계에서 role 필드 추가)
        String role = "ROLE_USER";

        // ✅ JwtUtil이 createToken(email)만 있어도 우선 OK
        String token = jwtUtil.createToken(member.getEmail());

        return LoginResponse.builder()
                .accessToken(token)
                .tokenType("Bearer")
                .role(role)
                .build();
    }
}
