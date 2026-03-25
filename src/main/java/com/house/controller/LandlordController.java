package com.house.controller;

import com.house.pojo.Result;
import com.house.pojo.User;
import com.house.service.LandlordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class LandlordController {

    @Autowired
    private LandlordService landlordService;

    /**
     * 获取房东列表
     */
    @GetMapping("/landlord/list")
    public Result getLandlordList() {
        List<User> landlordList = landlordService.getLandlordList();
        return Result.success(landlordList);
    }

    /**
     * 获取所有租户信息
     */
    @GetMapping("/tenant/list")
    public Result getAllTenantInfo() {
        List<User> tenantList = landlordService.getAllTenantInfo();
        return Result.success(tenantList);
    }


}
