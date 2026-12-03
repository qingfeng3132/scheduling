package com.example.scheduling.dto.order;


import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;


@Data
public class OrderQueryDTO {
    /**
     * 订单号，模糊匹配
     */
    private String orderNo;
    /**
     * 客户名称，模糊匹配
     */
    private String customerName;
    /**
     * 订单状态精准匹配
     */
    private Integer status;

    /**
     * 页码，从 1 开始
     */
    @NotNull(message = "页码不能为空")
    @Min(value = 1, message = "页码最小为 1")
    private Integer pageNum = 1;

    /**
     * 每页条数
     */
    @NotNull(message = "每页条数不能为空")
    @Min(value = 1, message = "每页条数最小为 1")
    @Max(value = 500, message = "每页条数不能超过 500")
    private Integer pageSize = 10;


}


