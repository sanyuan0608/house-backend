package com.house.controller;

import com.house.pojo.Result;
import com.house.pojo.SubWay;
import com.house.service.SubWayService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class SubWayController {

    @Autowired
    private SubWayService subWayService;

    /**
     * 获取地铁线路列表
     */
    @GetMapping("/subway/list")
    public Result getSubWayList() {
        List<SubWay> subWayList = subWayService.getSubWayList();
        return Result.success(subWayList);
    }

    /**
     * 新增地铁线路
     */
    @PostMapping("/subway/add")
    public Result addSubWay(@RequestBody SubWay subWay) {
        subWayService.addSubWay(subWay);
        return Result.success();
    }

    /**
     *  修改地铁线路
     */
    @PostMapping("/subway/update")
    public Result updateSubWay(@RequestBody SubWay subWay) {
        subWayService.updateSubWay(subWay);

        return Result.success();
    }

    /**
     * 批量删除地铁线路
     */
    @PostMapping("/subway/delete")
    public Result deleteSubWay(@RequestBody List<Integer> ids) {
        subWayService.deleteSubWay(ids);
        return Result.success();
    }
}
