package com.vendor.cloud.api.utils;

import com.vendor.cloud.api.constants.TokenType;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class JwtTokenUtil {

   @Value("${jwt.secret}")
   private String secret;

   @Value("${jwt.expiration}")
   private long expiration;

   public String getJwtToken(TokenType type, String email){
      if ( type == TokenType.REFRESH ) {
          expiration *= 3;
      }
      return Jwts
              .builder()
              .setSubject(email)
              .setIssuedAt(new Date())
              .setExpiration(new Date(System.currentTimeMillis() + expiration))
              .compact();
   }

   public Claims extractClaims(String token){
      return Jwts
              .parserBuilder()
              .build()
              .parseClaimsJwt(token)
              .getBody();
   }

   public boolean isExpired(String token){
      return extractClaims(token)
              .getExpiration()
              .before(new Date());
   }

   public boolean isValid(String token, String email){
      return extractClaims(token)
              .getSubject()
              .equals(email) && !isExpired(token);
   }

   public String extractUsername(String token){
      return extractClaims(token).getSubject();
   }
}
