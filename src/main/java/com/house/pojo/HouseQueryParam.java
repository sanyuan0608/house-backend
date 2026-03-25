package com.house.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class HouseQueryParam {
    private Integer pageNum = 1;  // 页码
    private Integer pageSize = 10;
    // 房屋标题
    private String title;
    // ** 租赁方式: entire整租, shared合租 */
    private String rentType;
    /**
     * 审核状态: 0待审核, 1通过, 2驳回
     */
    private Integer auditStatus;
    /**
     * 出租状态: 0下架, 1待租, 2已预定, 3已出租
     */
    private Integer houseStatus;

    //起租日期(最早可搬入时间)
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate rentStartTime;

    //租约截止日期(或最晚搬出时间)
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate rentEndTime;





}
