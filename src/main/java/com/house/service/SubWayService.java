package com.house.service;

import com.house.pojo.SubWay;

import java.util.List;

public interface SubWayService {
    /**
     * 获取地铁线路列表
     */
    List<SubWay> getSubWayList();

    /**
     * 新增地铁线路
     */
    void addSubWay(SubWay subWay);

    /**
     * 修改地铁线路
     */
    void updateSubWay(SubWay subWay);


    /**
     * 批量删除地铁线路
     */
    void deleteSubWay(List<Integer> ids);
}
