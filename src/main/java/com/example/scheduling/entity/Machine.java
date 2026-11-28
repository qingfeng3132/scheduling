package com.example.scheduling.entity;


import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.time.LocalDateTime;


@Data
@TableName("machine")
public class Machine {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String machineCode;
    private String machineName;
    private String machineType;
    private Integer status;
    @TableLogic
    private Integer deleted;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;

}
