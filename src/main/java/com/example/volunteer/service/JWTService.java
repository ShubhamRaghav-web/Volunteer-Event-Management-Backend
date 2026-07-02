package com.example.volunteer.service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;
import java.util.Date;

@Service
public class JWTService {

    @Value("${jwt.secret}")
    private String key ;

    private SecretKey getkey()  {

      byte byteKey[] =  Base64.getEncoder().encode(key.getBytes());
        SecretKey sk = Keys.hmacShaKeyFor(byteKey);
        return sk;
   }


    public String getToken(String username) throws NoSuchAlgorithmException {
      return  Jwts.builder()
              .subject(username)
              .issuedAt(new Date(System.currentTimeMillis()))
              .expiration(new Date(System.currentTimeMillis() + 1000*60*60))
              .signWith(getkey())
              .compact();



    }



    public String extractUsername(String token) {
       return Jwts.parser()
                .verifyWith(getkey())
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getSubject();

    }

    public boolean validate(String token, UserDetails user) {
        String username = extractUsername(token);
        return  username.equals(user.getUsername()) && !isExpired(token);
    }
    
    public boolean isExpired(String token){
      Date exp =  Jwts.parser()
                .verifyWith(getkey())
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getExpiration();

                return exp.before(new Date());
        
    }
}
