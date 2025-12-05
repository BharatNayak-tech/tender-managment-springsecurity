package com.fresco.tenderManagement.security;


import com.fresco.tenderManagement.model.UserModel;
import com.fresco.tenderManagement.repository.RoleRepository;
import com.fresco.tenderManagement.service.UserService;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import java.io.Serializable;
import java.security.Key;
import java.util.*;
import java.util.function.Function;

@Component
public class JWTUtil implements Serializable {

    /**
     *JWTUtil Can be used for JWT operations
     */


    private static final long serialVersionUID = 654352132132L;

    public static final long JWT_TOKEN_VALIDITY = 500 * 60 * 60L;

    private final String secretKey = "5367566B59703373367639792F423F4528482B4D6251655468576D5A71347";

private Key getsigninKey(){
  // return Keys.hmacShaKeyFor(secretKey.getBytes());

    byte[] decode = Decoders.BASE64.decode(secretKey);
    return Keys.hmacShaKeyFor(decode);
}

public<T> T extractClaim(String token ,Function<Claims,T> claimResolver){
    final Claims claims=extractAllClaims(token);
    return  claimResolver.apply(claims);
}


private Claims extractAllClaims(String token){
  return   Jwts.parserBuilder()
            .setSigningKey(getsigninKey())
            .build()
            .parseClaimsJws(token)
            .getBody();
}

public String extractUsername(String token){
    return extractClaim(token,Claims::getSubject);
}

public Date extractExpiration(String  token){
    return extractClaim(token,Claims::getExpiration);
}

public boolean isTokenExpired(String token){
   return extractExpiration(token).before(new Date());
}

public boolean validateToken(String token ,UserDetails userDetails){
    String username = extractUsername(token);
    return username.equals(userDetails.getUsername())&& !isTokenExpired(token);
}

public  String  generateToken(UserDetails userDetails){
     return buildToken(new HashMap<>(),userDetails);
}

public String buildToken(Map<String,Object> claims,UserDetails userDetails){

    return Jwts.builder()
            .setClaims(claims)
            .setSubject(userDetails.getUsername())
            .setIssuedAt(new Date())
            .setExpiration(new Date(System.currentTimeMillis()+JWT_TOKEN_VALIDITY))
            .signWith(getsigninKey(),SignatureAlgorithm.HS256)
            .compact();
}




}