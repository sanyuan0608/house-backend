package com.house.controller;

import com.house.pojo.LoginVO;
import com.house.pojo.Result;
import com.house.pojo.User;
import com.house.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class UserController {

    @Autowired
    private UserService userService;

    /**
     * 登录
     */
    @PostMapping("/login")
    public Result login(@RequestBody User user) {
        LoginVO loginUser = userService.login(user);
        return loginUser != null ? Result.success(loginUser) : Result.error("用户名或密码错误");
    }

    /**
     * 注册
     */
    @PostMapping("/register")
    public Result register(@RequestBody User user) {
        User registerUser = userService.reginster(user);
        return Result.success();
    }

    /**
     * 获取用户信息
     */
    @GetMapping("/user/info")
    public Result getCurrentUserInfo() {

        User user = userService.getByIdWithoutParam();


        return Result.success(user);
    }

    /**
     * 获取所有管理员信息
     */
    @GetMapping("/user/list")
    public Result getAllUserInfo() {

        List<User> user= userService.getAllUserInfo();

        return Result.success(user);
    }

    /**
     * 根据ID查询用户信息
     */
    @GetMapping("/user/{id}")
    public Result getUserById(@PathVariable Integer id) {

            User user = userService.getByIdUserInfo(id);
            return Result.success(user);
    }

    /**
     * 修改用户信息
     */
    @PostMapping("/user/update")
    public Result updateUser(@RequestBody User user) {
        userService.updateUser(user);
        return Result.success();
    }

    /**
     * 新增管理员
     */
    @PostMapping("/user/add")
    public Result addUser(@RequestBody User user) {
        userService.addUser(user);
        return Result.success();
    }

    /**
     * 批量删除管理员
     */
    @DeleteMapping("/user/delete")
    public Result deleteUser(@RequestParam List<Integer> ids) {
        userService.deleteUser(ids);
        return Result.success();
    }


}
