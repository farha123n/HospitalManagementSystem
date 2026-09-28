package com.hospital.HospitalManagementSystem.Security;


import com.hospital.HospitalManagementSystem.Entity.UserEntity;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtBuilder;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;


import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.security.Security;
import java.util.Date;

@Component
public class AuthUtil {
    @Value("${jwt_secret_key}")
    private String jwtSecurity;

    private SecretKey getSecurityKey(){
        return Keys.hmacShaKeyFor(jwtSecurity.getBytes(StandardCharsets.UTF_8));
    }
    public String generateAccessToken(UserEntity userEntity){
        return Jwts.builder()
                .subject(userEntity.getUsername())
                .claim("userId", userEntity.getId().toString())
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + 1000L * 60 * 10))
                .signWith(getSecurityKey())
                .compact();
    }
    public  String getUserNameFromToken(String token){
        Claims claims= Jwts.parser().verifyWith(getSecurityKey())
                .build().
                parseSignedClaims(token).
                getPayload();
        return claims.getSubject();

    }
}
