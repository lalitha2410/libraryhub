package com.libraryhub.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import java.security.Key;
import java.util.Date;
import java.util.function.Function;

@Component
public class JwtUtil {
    @Value("${app.jwt.secret}") private String secret;
    @Value("${app.jwt.expiration}") private Long expiration;
    private Key key() { return Keys.hmacShaKeyFor(secret.getBytes()); }
    public String generate(UserDetails u) {
        return Jwts.builder().setSubject(u.getUsername()).setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + expiration))
                .signWith(key(), SignatureAlgorithm.HS256).compact();
    }
    public String username(String token) { return claim(token, Claims::getSubject); }
    public <T> T claim(String token, Function<Claims, T> r) {
        return r.apply(Jwts.parserBuilder().setSigningKey(key()).build().parseClaimsJws(token).getBody());
    }
    public boolean validate(String token, UserDetails u) {
        return username(token).equals(u.getUsername()) && !claim(token, Claims::getExpiration).before(new Date());
    }
}
