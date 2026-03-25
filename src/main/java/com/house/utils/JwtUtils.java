    package com.house.utils;

    import io.jsonwebtoken.Claims;
    import io.jsonwebtoken.Jwts;
    import io.jsonwebtoken.SignatureAlgorithm;

    import java.nio.charset.StandardCharsets;
    import java.util.Date;
    import java.util.Map;

    public class JwtUtils {
        private static final String SECRET_KEY = "hanxigongxueyuan_house_rent_system_secret_key_2026";
        private static final long EXPIRE_TIME = 24 * 60 * 60 * 1000;

        /**
         * 生成JWT令牌
         */
        public static String generateToken(Map<String, Object> claims) {
            return Jwts.builder()
                    .setClaims(claims)
                    .setExpiration(new Date(System.currentTimeMillis() + EXPIRE_TIME))
                    .signWith(SignatureAlgorithm.HS256, SECRET_KEY.getBytes(StandardCharsets.UTF_8))
                    .compact();
        }

        /**
         * 解析JWT令牌
         */
        public static Claims parseToken(String token) throws Exception {
            return Jwts.parserBuilder()
                    .setSigningKey(SECRET_KEY.getBytes(StandardCharsets.UTF_8))
                    .build()
                    .parseClaimsJws(token)
                    .getBody();
        }
    }
