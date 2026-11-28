package com.example.scheduling.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("process")
public class WorkProcess {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long workpieceId;
    private Integer seqNo;
    private String processName;
    private BigDecimal standardTime;
    @TableLogic
    private Integer deleted;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;


}
