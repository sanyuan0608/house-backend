package com.house.service.impl;

import com.house.mapper.SubWayMapper;
import com.house.pojo.SubWay;
import com.house.service.SubWayService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SubWayServiceImpl implements SubWayService {

    @Autowired
    private SubWayMapper subWayMapper;

    /**
     * 获取地铁线路列表
     */
    @Override
    public List<SubWay> getSubWayList() {
        return subWayMapper.getSubWayList();
    }

    /**
     * 新增地铁线路
     */
    @Override
    public void addSubWay(SubWay subWay) {
        subWayMapper.addSubWay(subWay);
    }

    /**
     * 修改地铁线路
     */
    @Override
    public void updateSubWay(SubWay subWay) {
        subWayMapper.updateSubWay(subWay);

    }

    /**
     * 批量删除地铁线路
     */
    @Override
    public void deleteSubWay(List<Integer> ids) {

        subWayMapper.deleteSubWay(ids);
    }


}
