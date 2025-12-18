package com.example.clientapi.utils;

import io.jsonwebtoken.Jwts;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

@Component
public class JwtUtils {
  private final SecretKey secretkey = Jwts.SIG.HS256.key().build();

  public String generateJwtToken(String email) {
    return Jwts.builder()
            .subject(email)
            .issuedAt(new Date())
            .expiration(new Date(System.currentTimeMillis()+60*60*1000))
            .claims()
            .add("email", email)
            .add("signedBy", "client-api")
            .and()
            .signWith(secretkey)
            .compact();
  }
}