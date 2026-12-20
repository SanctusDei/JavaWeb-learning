package com.sanctusdei.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.Map;
import java.util.Objects;

public final class JwtUtils {

    // JWT 签名密钥
    private static final SecretKey KEY = Keys.hmacShaKeyFor(
            Decoders.BASE64.decode(
                    Objects.requireNonNull(
                            System.getenv("JWT_SECRET"),
                            "JWT_SECRET is not configured"
                    )
            )
    );

    // JWT 有效期：12 小时
    private static final long EXPIRE = 12 * 60 * 60 * 1000L;

    private JwtUtils() {
    }

    /**
     * 生成 JWT 令牌
     *
     * @param claims 自定义载荷
     * @return JWT 令牌
     */
    public static String generateJwt(Map<String, Object> claims) {
        return Jwts.builder()
                .claims(claims)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + EXPIRE))
                .signWith(KEY, Jwts.SIG.HS256)
                .compact();
    }

    /**
     * 解析并验证 JWT 令牌
     *
     * @param jwt JWT 令牌
     * @return JWT 载荷
     */
    public static Claims parseJwt(String jwt) {
        return Jwts.parser()
                .verifyWith(KEY)
                .build()
                .parseSignedClaims(jwt)
                .getPayload();
    }
}