package com.house.pojo;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Data
public class House {

    /** 房屋id */
    private Integer id;
    /** 房屋标题 */
    private String title;
    /** 所属房东id */
    private Integer landlordId;

    // --- 1. 地理位置 ---
    /** 省份 */
    private String province;
    /** 城市 */
    private String city;
    /** 区县 */
    private String district;
    /** 详细地址 */
    private String address;
    /** 高德行政区划代码(用于精准定位) */
    private String adcode;
    /** 地图经度(高德坐标系) */
    private BigDecimal longitude;
    /** 地图纬度(高德坐标系) */
    private BigDecimal latitude;

    // --- 2. 交通信息 ---
    /** 靠近的地铁线路 */
    private String subwayLine;
    /** 靠近的地铁站点 */
    private String subwayStation;
    /** 步行至地铁距离(米) */
    private Integer subwayDistance;
    /** 简短交通描述(如: 出门即公交站, 近1号线) */
    private String trafficInfo;

    // --- 3. 核心租赁属性 ---
    /** 租赁方式: entire整租, shared合租 */
    private String rentType;
    /** 月租金 */
    private BigDecimal price;
    /** 押金方式 */
    private String depositType;
    /** 建筑面积(平米) */
    private BigDecimal area;
    /** 朝向 */
    private String orientation;
    /** 装修程度 */
    private String decoration;

    // --- 4. 户型与楼层 ---
    /** 室 */
    private Integer bedroomCount;
    /** 厅 */
    private Integer parlorCount;
    /** 卫 */
    private Integer bathroomCount;
    /** 所在楼层 */
    private Integer floor;
    /** 总楼层 */
    private Integer totalFloor;

    // --- 5. 设施开关 (1有, 0无) ---
    /** 宽带开关: 1有, 0无 */
    private Integer hasWifi;
    /** 空调开关: 1有, 0无 */
    private Integer hasAirConditioner;
    /** 洗衣机开关: 1有, 0无 */
    private Integer hasWashingMachine;
    /** 冰箱开关: 1有, 0无 */
    private Integer hasRefrigerator;
    /** 热水器开关: 1有, 0无 */
    private Integer hasWaterHeater;
    /** 床开关: 1有, 0无 */
    private Integer hasBed;
    /** 暖气开关: 1有, 0无 */
    private Integer hasHeating;
    /** 衣柜开关: 1有, 0无 */
    private Integer hasWardrobe;
    /** 天然气开关: 1有, 0无 */
    private Integer hasGas;
    /** 电梯开关: 1有, 0无 */
    private Integer hasElevator;

    // --- 6. 图片、视频与标签 ---
    /** 列表页封面图 */
    private String coverImage;
    /** 更多图片(逗号隔开) */
    private String imageUrls;
    /** 特色标签(如: 随时看房, 首次出租) */
    private String tags;

    // --- 7. 描述与状态 ---
    /** 详细描述 */
    private String description;
    /** 审核状态: 0待审核, 1通过, 2驳回 */
    private Integer auditStatus;
    /** 出租状态: 0下架, 1待租, 2已预定, 3已出租 */
    private Integer houseStatus;
    /** 审核说明 */
    private String auditRemark;
    /** 浏览量 */
    private Integer viewCount;

    // --- 8. 记录时间 ---
    /** 发布时间 */
    private Date createTime;
    /** 修改时间 */
    private Date updateTime;

    //起租日期(最早可搬入时间)
    private Date rentStartTime;

    //租约截止日期(或最晚搬出时间)
    private Date rentEndTime;


}
