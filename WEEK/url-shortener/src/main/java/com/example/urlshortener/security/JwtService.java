package com.example.urlshortener.security;
import io.jsonwebtoken.*;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import javax.crypto.SecretKey;
import java.util.Date;
@Service
public class JwtService {
 @Value("${jwt.secret}") private String secret;
 @Value("${jwt.expiration}") private long expiration;
 private SecretKey key(){return Keys.hmacShaKeyFor(Decoders.BASE64.decode(secret));}
 public String generateToken(String username){
  long now=System.currentTimeMillis();
  return Jwts.builder().subject(username).issuedAt(new Date(now))
   .expiration(new Date(now+expiration)).signWith(key()).compact();
 }
 public String extractUsername(String token){return claims(token).getSubject();}
 public boolean isTokenValid(String token,String username){
  Claims c=claims(token); return username.equals(c.getSubject()) && c.getExpiration().after(new Date());
 }
 private Claims claims(String token){
  return Jwts.parser().verifyWith(key()).build().parseSignedClaims(token).getPayload();
 }
}
