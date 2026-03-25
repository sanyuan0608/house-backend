package com.house;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.junit.jupiter.api.Test;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.HashMap;

public class JwtTest {

    @Test
    public void testGenerateJwt() {
        HashMap<String, Object> dataMap = new HashMap<>();
        dataMap.put("id", 1);
        dataMap.put("username", "admin");

        String secretKey = "shanxigongxueyuan_house_management_system_secret_key_2026";

        String jwt = Jwts.builder()
                .addClaims(dataMap)  // 添加数据
                .setExpiration(new Date(System.currentTimeMillis() + 3600*1000))  //过期时间
                .signWith(SignatureAlgorithm.HS256, secretKey.getBytes(StandardCharsets.UTF_8)) // 签名
                .compact();  // 生成jwt
        System.out.println(jwt);
    }

    @Test
    public void testParseJwt() {
        String token = "eyJhbGciOiJIUzI1NiJ9.eyJpZCI6MSwidXNlcm5hbWUiOiJhZG1pbiIsImV4cCI6MTc2ODQ2MzI0M30.1d9rKFDdtt4nBHInzjnjf4MLfrrdLhvVysw7Bxq9AuY";
        String secretKey = "shanxigongxueyuan_house_management_system_secret_key_2026";

        Claims claims = Jwts.parserBuilder()
                .setSigningKey(secretKey.getBytes(StandardCharsets.UTF_8)) // 设置密钥
                .build()// 创建解析器
                .parseClaimsJws(token)// 解析jwt
                .getBody();// 获取数据

        System.out.println( claims);
    }
}
