package com.house.mapper;

import com.house.pojo.HouseQueryParam;
import org.apache.ibatis.annotations.Mapper;
import com.house.pojo.House;

import java.util.List;

@Mapper
public interface HouseMapper {

    /**
     * 查询所有房屋数据
     */
    public List<House> getHouseList(HouseQueryParam houseQueryParam);

    /**
     * 新增房屋
     */
    void addHouse(House house);

    /**
     * 修改房屋
     */
    void updateHouse(House house);

    /**
     * 根据id查询房屋信息
     */
    House getHouseById(Integer id);

    /**
     * 批量删除房屋信息
     */
    void deleteHouse(List<Integer> ids);

    /**
     * 禁用房屋信息
     */
    void houseOff(Integer id, Integer status);

    /**
     * 审核房屋信息
     */
    void houseAudit(Integer id, Integer status);
}
