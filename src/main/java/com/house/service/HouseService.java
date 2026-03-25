package com.house.service;
import com.house.pojo.House;
import com.house.pojo.HouseQueryParam;
import com.house.pojo.PageResult;

import java.util.List;

public interface HouseService {
    /**
     * 获取房屋列表
     */
    PageResult<House> getHouseList(HouseQueryParam houseQueryParam);

    /**
     * 新增房屋
     */
    void addHouse(House house);

    /**
     * 修改房屋
     */
    void updateHouse(House house);

    /**
     * 根据ID 查询房屋
     */
    House getHouseById(Integer id);

    /**
     * 删除房屋
     */
    void deleteHouse(List<Integer> ids);

    /**
     * 上架/下架房屋
     */
    void houseOff(Integer id, Integer status);

    /**
     * 审核房屋
     */
    void houseAudit(Integer id, Integer status);
}
