package com.sanctusdei;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import org.junit.jupiter.api.Test;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.Map;

public class JwtTest {

    private static final SecretKey KEY =
            Jwts.SIG.HS256.key().build();

    private String generateJwt() {
        Map<String, Object> claims = Map.of(
                "id", 10,
                "username", "itheima"
        );

        return Jwts.builder()
                .claims(claims)
                .expiration(new Date(System.currentTimeMillis() + 12 * 3600_000L))
                .signWith(KEY, Jwts.SIG.HS256)
                .compact();
    }

    @Test
    public void testGenJwt() {
        String jwt = generateJwt();

        System.out.println(jwt);
    }

    @Test
    public void testParseJwt() {
        String jwt = generateJwt();

        Claims claims = Jwts.parser()
                .verifyWith(KEY)
                .build()
                .parseSignedClaims(jwt)
                .getPayload();

        System.out.println(claims);
    }

}