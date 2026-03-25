package com.house.service;

import com.house.pojo.LoginVO;
import com.house.pojo.User;

import java.util.List;

public interface UserService {
    /**
     * 登录
     */
    LoginVO login(User user);

    /**
     * 注册
     */
    User reginster(User user);

    /**
     * 获取用户信息
     */
    User getByIdWithoutParam();

    /**
     * 获取所有用户信息
     */
    List<User> getAllUserInfo();

    /**
     * 根据ID来查询用户信息
     */
    User getByIdUserInfo(Integer id);

    /**
     * 修改用户信息
     */
    void updateUser(User user);

    /**
     * 添加用户信息
     */
    void addUser(User user);

    /**
     * 批量删除用户信息
     */
    void deleteUser(List<Integer> ids);
}
