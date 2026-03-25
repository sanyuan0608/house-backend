package com.house.service.impl;

import com.house.mapper.UserMapper;
import com.house.pojo.LoginVO;
import com.house.pojo.User;
import com.house.service.UserService;
import com.house.utils.BaseContext;
import com.house.utils.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    /**
     * 登录
     */
    @Override
    public LoginVO login(User user) {
        User loginUser = userMapper.login(user);
        if (loginUser == null) {
            throw new RuntimeException("用户名或密码错误");
        }

        if(loginUser.getStatus() == 0){
            throw new RuntimeException("用户被禁用");
        }

        Map<String, Object> claims = new HashMap<>();
        claims.put("id", loginUser.getId());
        claims.put("username", loginUser.getUsername());
        claims.put("role", loginUser.getRole());

        String token = JwtUtils.generateToken(claims);
        loginUser.setToken(token);

        LoginVO loginVO = new LoginVO();
        loginVO.setId(loginUser.getId());
        loginVO.setToken(loginUser.getToken());
        loginVO.setUsername(loginUser.getUsername());
        loginVO.setRole(loginUser.getRole());
        loginVO.setNickname(loginUser.getNickname());

        return loginVO;
    }

    /**
     * 注册
     */
    @Override
    public User reginster(User user) {

        User userByName = userMapper.getUserByName(user.getUsername());
        if (userByName != null) {
            throw new RuntimeException("用户名已存在");
        }

        user.setCreateTime(LocalDate.now());
        user.setUpdateTime(LocalDate.now());
        user.setStatus(1);

        userMapper.register(user);


        return user;
    }

    /**
     * 获取用户信息
     */
    @Override
    public User getByIdWithoutParam() {
        Long currentId = BaseContext.getCurrentId();

        // 去数据库查
        User user = userMapper.selectById(currentId);

//        user.setAvatar("/pic/ScreenShot_2026-01-17_211240_348.png");
        // 屏蔽密码
        user.setPassword(null);
        return user;
    }

    /**
     * 获取所有用户信息
     */
    @Override
    public List<User> getAllUserInfo() {
        List<User> allUsers = userMapper.getAllUserInfo();

        // 使用 Stream 流进行过滤
        List<User> admins = allUsers.stream()
                .filter(user -> "admin".equals(user.getRole()))
                .collect(Collectors.toList());

        return admins;
    }

    /**
     * 获取用户信息
     */
    @Override
    public User getByIdUserInfo(Integer id) {
        User user = userMapper.getByIdUserInfo(id);
        return user;
    }

    /**
     * 修改用户信息
     */
    @Override
    public void updateUser(User user) {
        userMapper.updateUser(user);
    }

    /**
     * 添加用户信息
     */
    @Override
    public void addUser(User user) {

        user.setCreateTime(LocalDate.now());
        user.setUpdateTime(LocalDate.now());
        user.setPassword("123");

        userMapper.addUser(user);
    }

    /**
     * 批量删除用户信息
     */
    @Override
    public void deleteUser(List<Integer> ids) {

        userMapper.deleteUser(ids);
    }
}
