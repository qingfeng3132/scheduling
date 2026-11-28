package com.example.scheduling.entity;


import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("workpiece")
public class Workpiece {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long orderId;
    private String wpCode;
    private String wpName;
    private Integer quantity;


    @TableLogic
    private Integer deleted;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;


}
