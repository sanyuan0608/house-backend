package com.house.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.house.mapper.HouseMapper;
import com.house.pojo.House;
import com.house.pojo.HouseQueryParam;
import com.house.pojo.PageResult;
import com.house.service.HouseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class HouseServiceImpl implements HouseService {

    @Autowired
    private HouseMapper houseMapper;

    /**
     * 获取房屋列表
     */
    @Override
    public PageResult<House> getHouseList(HouseQueryParam houseQueryParam) {

        PageHelper.startPage(houseQueryParam.getPageNum(), houseQueryParam.getPageSize());

        List<House> houseList = houseMapper.getHouseList(houseQueryParam);

        Page<House> p = (Page<House>) houseList;

        return new PageResult<>(p.getTotal(), p.getResult());
    }

    /**
     * 新增房屋
     */
    @Override
    public void addHouse(House house) {

        house.setLandlordId(1);
        house.setUpdateTime(new Date());
        house.setCreateTime(new Date());

        // 建议：设置初始状态
        house.setAuditStatus(0); // 0-待审核
        house.setHouseStatus(1); // 1-待租
        house.setTags("随时看房");  // 特色标签

        houseMapper.addHouse(house);
    }

    /**
     * 修改房屋
     */
    @Override
    public void updateHouse(House house) {
        houseMapper.updateHouse(house);
    }

    /**
     * 根据id查询房屋
     */
    @Override
    public House getHouseById(Integer id) {
        return houseMapper.getHouseById(id);
    }

    @Override
    public void deleteHouse(List<Integer> ids) {
        houseMapper.deleteHouse(ids);
    }

    /**
     * 禁用/启用房屋
     */
    @Override
    public void houseOff(Integer id, Integer status) {
        houseMapper.houseOff(id, status);
    }

    /**
     * 审核房屋
     */
    @Override
    public void houseAudit(Integer id, Integer status) {
        houseMapper.houseAudit(id, status);
    }
}
