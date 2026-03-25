package com.house.pojo;

import lombok.Data;

@Data
public class LoginVO {
    private Integer id;
    private String username;
    private String role;
    private String token;
    private String nickname;
}
