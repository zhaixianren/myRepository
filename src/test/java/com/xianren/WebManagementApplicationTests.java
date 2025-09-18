package com.xianren;


import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.aspectj.lang.annotation.*;
import org.junit.jupiter.api.Test;

import java.security.Key;
import java.util.Date;

//@SpringBootTest

class WebManagementApplicationTests {



    @Test
    public void testGenJwt(){
        // 生成用于签名的密钥，长度需符合HS256算法要求（32字节及以上）
        Key key = Keys.hmacShaKeyFor("xianrenxianrenxianrenxianrenxianren12".getBytes());

        // 构建JWT令牌
        String jwt = Jwts.builder()
                .subject("user1") // 设置主题（如用户名）
                .issuer("xianren") // 设置签发人
                .issuedAt(new Date()) // 设置签发时间
                .expiration(new Date(System.currentTimeMillis() + 3600_000)) // 设置过期时间（1小时后）
                .claim("role", "admin") // 添加自定义声明
                .signWith(key) // 使用密钥签名
                .compact(); // 生成JWT字符串

        // 打印生成的JWT令牌
        System.out.println(jwt);
    }
    @Test
    public void testParseJwt() {
        // 生成用于签名的密钥，长度需符合HS256算法要求（32字节及以上）
        Key key = Keys.hmacShaKeyFor("xianrenxianrenxianrenxianrenxianren12".getBytes());

        // 构建JWT令牌
        String jwt = Jwts.builder()
                .subject("user1") // 设置主题（如用户名）
                .issuer("xianren") // 设置签发人
                .issuedAt(new Date()) // 设置签发时间
                .expiration(new Date(System.currentTimeMillis() + 3600_000)) // 设置过期时间（1小时后）
                .claim("role", "admin") // 添加自定义声明
                .signWith(key) // 使用密钥签名
                .compact(); // 生成JWT字符串

        // 解析 JWT
        Claims claimsJws = Jwts.parser()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(jwt)
                .getBody();
        System.out.println(claimsJws);

    }



}
