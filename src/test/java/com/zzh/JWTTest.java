package com.zzh;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.junit.jupiter.api.Test;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class JWTTest {


    /**
     * 生成JWT令牌
     */
    @Test
    public void testGenerateToken() {
        Map<String, Object> claims = new HashMap<>();
        claims.put("id", 1);
        claims.put("username", "zzh");

        String token = Jwts.builder().signWith(SignatureAlgorithm.HS256, "emVuZ3poYW9odWFuZw==")
               .addClaims(claims)
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60))
                .compact();

        System.out.println(token);
        //eyJhbGciOiJIUzI1NiJ9.eyJpZCI6MSwidXNlcm5hbWUiOiJ6emgiLCJleHAiOjE3Nzk4Nzc4ODF9.Dww5g-pHTXmtLdj9utdBDnXq5Y3yj2rLpe-lpD8pnJc
    }

    /**
     * 解析JWT令牌
     */
    @Test
    public void testParseToken() {
        String token = "eyJhbGciOiJIUzI1NiJ9.eyJpZCI6MSwidXNlcm5hbWUiOiJ6emgiLCJleHAiOjE3Nzk4Nzc4ODF9.Dww5g-pHTXmtLdj9utdBDnXq5Y3yj2rLpe-lpD8pnJc";
        Claims claims = Jwts.parser().setSigningKey("emVuZ3poYW9odWFuZw==")
                        .parseClaimsJws( token)
                                .getBody();

        System.out.println(claims);
    }
}
