package com.house.controller;

import com.github.pagehelper.PageInfo;
import com.house.pojo.House;
import com.house.pojo.HouseQueryParam;
import com.house.pojo.PageResult;
import com.house.pojo.Result;
import com.house.service.HouseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class HouseController {

    @Autowired
    private HouseService houseService;
    /**
     * 分页获取房屋列表
     */
    @GetMapping("/house/list")
    public Result getHouseList(HouseQueryParam houseQueryParam) {

        PageResult<House> pageResult = houseService.getHouseList(houseQueryParam);
        return Result.success(pageResult);

    }

    /**
     * 添加房屋信息
     */
    @PostMapping("/house/add")
    public Result addHouse(@RequestBody House house) {
        houseService.addHouse(house);
        return Result.success();
    }

    /**
     * 修改房屋信息
     */
    @PostMapping("/house/update")
    public Result updateHouse(@RequestBody House house) {
        houseService.updateHouse(house);
        return Result.success();
    }

    /**
     * 根据ID来查询房屋信息
     */
    @GetMapping("/house/{id}")
    public Result getHouseById(@PathVariable Integer id) {
        House house = houseService.getHouseById(id);
        return Result.success(house);
    }

    /**
     * 批量删除房屋信息
     */
    @DeleteMapping("/house/delete")
    public Result deleteHouse(@RequestParam List<Integer> ids) {
        houseService.deleteHouse(ids);
        return Result.success();
    }

    /**
     * 房屋下架功能
     */
    @PutMapping("/house/off/{id}/{status}")
    public Result houseOff(@PathVariable Integer id, @PathVariable Integer status) {
        houseService.houseOff(id, status);
        return Result.success();
    }

    /**
     * 房屋审核功能
     */
    @PutMapping("/house/audit/{id}/{status}")
    public Result houseAudit(@PathVariable Integer id, @PathVariable Integer status) {
        houseService.houseAudit(id, status);
        return Result.success();
    }

}
