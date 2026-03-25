package com.house.mapper;

import com.house.pojo.SubWay;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface SubWayMapper {
    /**
     * 获取地铁线路列表
     */
    public List<SubWay> getSubWayList();

    /**
     * 添加地铁线路
     */
    void addSubWay(SubWay subWay);

    /**
     * 修改地铁线路
     */
    void updateSubWay(SubWay subWay);


    /**
     * 删除地铁线路
     */
    void deleteSubWay(List<Integer> ids);
}
