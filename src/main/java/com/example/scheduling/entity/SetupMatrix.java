package com.example.scheduling.entity;


import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("setup_matrix")
public class SetupMatrix {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long machineId;
    private Long fromWpId;
    private Long toWpId;
    private BigDecimal setupTime;
    @TableLogic
    private Integer deleted;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
