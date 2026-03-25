package com.house.mapper;

import com.house.pojo.LoginVO;
import com.house.pojo.User;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface UserMapper {
    /**
     * 登录
     */
    User login(User user);

    /**
     * 注册
     */
    void register(User user);

    /**
     * 根据用户名查询信息
     */
    User getUserByName(String username);

    /**
     * 根据id查询用户信息
     */
    User selectById(Long currentId);

    List<User> getAllUserInfo();

    /**
     * 根据id查询用户信息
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
