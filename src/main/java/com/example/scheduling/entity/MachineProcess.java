package com.example.scheduling.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.math.BigDecimal;

@Data
@TableName("machine_process")
public class MachineProcess {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long machineId;
    private Long processId;
    private BigDecimal processTime;

}
