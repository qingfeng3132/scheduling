package com.example.scheduling.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.example.scheduling.common.enums.OrderStatus;
import lombok.Data;

import java.time.LocalDateTime;


@Data
@TableName("production_order")
public class ProductionOrder {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String orderNo;
    private String customerName;
    private Integer quantity;
    private LocalDateTime dueDate;
    private Integer priority;
    private OrderStatus status;

    @TableLogic
    private Integer deleted;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;

}
