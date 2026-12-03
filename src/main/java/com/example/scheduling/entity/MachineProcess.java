package com.example.scheduling.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("machine_process")
public class MachineProcess {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long machineId;
    private Long processId;
    private BigDecimal processTime;
    @TableLogic
    private Integer deleted;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;

}
