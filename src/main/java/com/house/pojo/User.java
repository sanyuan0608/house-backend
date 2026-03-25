package com.house.pojo;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {
    private Integer id;   // 用户id
    private String username; // 用户名
    //允许从前端写入(WRITE)，但不允许输出到前端(READ)
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String password; // 密码
    private String nickname; // 昵称
    private String phone; // 手机号
    private String role; // 'admin', 'landlord', 'tenant'
    private Integer status; // 状态: 0: 禁用, 1: 正常
    private LocalDate createTime; // 创建时间
    private LocalDate updateTime; // 更新时间
    //头像
    private String avatar;

    private String token; // JWT令牌
}
