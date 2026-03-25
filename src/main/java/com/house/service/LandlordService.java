package com.house.service;

import com.house.pojo.User;

import java.util.List;

public interface LandlordService {
    /**
     * 获取房东列表
     */
    List<User> getLandlordList();

    /**
     * 获取所有租客信息
     */
    List<User> getAllTenantInfo();
}
