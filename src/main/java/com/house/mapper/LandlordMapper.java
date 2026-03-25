package com.house.mapper;

import com.house.pojo.User;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface LandlordMapper {

    /**
     * 获取房东列表
     */
    List<User> getALlLandlordInfo();

    /**
     * 获取租客列表
     */
    List<User> getAllTentantInfo();
}
