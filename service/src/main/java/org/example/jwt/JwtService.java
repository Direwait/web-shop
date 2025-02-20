package org.example.jwt;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.UnsupportedJwtException;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.security.JwtAuthenticationDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;

@Component
public class JwtService {
    private static final Logger log = LogManager.getLogger(JwtService.class);

    @Value("${jwt.secret}")
    private String jwtSecret;

    public JwtAuthenticationDTO generateAuthToken(String mail){
        JwtAuthenticationDTO jwtDto = new JwtAuthenticationDTO();
        jwtDto.setToken(generateJwtToken(mail));
        jwtDto.setToken(generateJwtRefreshToken(mail));
        return jwtDto;
    }

    public JwtAuthenticationDTO refreshBaseToken(String mail, String refreshToken){
        JwtAuthenticationDTO jwtDto = new JwtAuthenticationDTO();
        jwtDto.setToken(generateJwtToken(mail));
        jwtDto.setRefreshToken(refreshToken);
        return jwtDto;
    }

    public boolean validateJwtToken(String token){
        try{
            Jwts.parser()
                    .verifyWith(getSingInKey())
                    .build()
                    .parseSignedClaims(token)
                    .getPayload();
            return true;
        } catch (ExpiredJwtException expiredJwtException) {
            log.error("ExpiredJwtException jwtException", expiredJwtException);
        } catch (UnsupportedJwtException unsupportedJwtException) {
            log.error("UnsupportedJwtException unsupportedJwtException", unsupportedJwtException);
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
        return false;
    }

    public String getMailFromToken(String token){
        Claims claims = Jwts.parser()
                .verifyWith(getSingInKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
        return claims.getSubject();
    }

    private String generateJwtToken(String mail){
        Date date = Date.from(LocalDateTime.now().plusMinutes(1).atZone(ZoneId.systemDefault()).toInstant());
        return Jwts.builder()
                .subject(mail)
                .expiration(date)
                .signWith(getSingInKey())
                .compact();
    }

    private String generateJwtRefreshToken(String mail){
        Date date = Date.from(LocalDateTime.now().plusDays(1).atZone(ZoneId.systemDefault()).toInstant());
        return Jwts.builder()
                .subject(mail)
                .expiration(date)
                .signWith(getSingInKey())
                .compact();
    }

    private SecretKey getSingInKey() {
        byte[] keyBytes = Decoders.BASE64.decode(jwtSecret);
        return Keys.hmacShaKeyFor(keyBytes);
    }
}
