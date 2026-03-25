package com.house.service.impl;

import com.house.mapper.LandlordMapper;
import com.house.pojo.User;
import com.house.service.LandlordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class LandlordServiceImpl implements LandlordService {

    @Autowired
    private LandlordMapper landlordMapper;



    /**
     * 获取房东列表
     */
    @Override
    public List<User> getLandlordList() {

        List<User> allUsers = landlordMapper.getALlLandlordInfo();

        // 使用 Stream 流进行过滤
        List<User> landlords = allUsers.stream()
                .filter(user -> "landlord".equals(user.getRole()))
                .collect(Collectors.toList());

        return landlords;
    }

    /**
     * 获取租客列表
     */
    @Override
    public List<User> getAllTenantInfo() {

        List<User> allUsers = landlordMapper.getAllTentantInfo();

        // 使用 Stream 流进行过滤
        List<User> tenant = allUsers.stream()
                .filter(user -> "tenant".equals(user.getRole()))
                .collect(Collectors.toList());

        return tenant;
    }
}
