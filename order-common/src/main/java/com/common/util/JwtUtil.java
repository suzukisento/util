package com.common.util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class JwtUtil {
    private static final String SECRET = "sakurasora_sakurasaku_sakurajima";
    private static final int EXPIRE = 1000 * 60 * 60 * 24;
    public String createJwt(String username,String role){
        return Jwts.builder()
                .setSubject( username)
                .claim("role", role)
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRE))
                .compact();
    }
    public Claims parseJwt(String jwt){
        return Jwts.parser()
                .setSigningKey(SECRET)//密钥
                .parseClaimsJws(jwt)//解析参数
                .getBody();
    }
    public String getUsername(String jwt){
        return parseJwt(jwt).getSubject();
    }
    public String getRole(String jwt){
        return (String) parseJwt(jwt).get("role");
    }

}
