package com.example.scheduling.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.example.scheduling.common.Result;
import com.example.scheduling.dto.order.OrderQueryDTO;
import com.example.scheduling.entity.ProductionOrder;
import com.example.scheduling.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


/**
 * 生产订单接口
 *
 * @author qingfeng
 * @date 2026/12/03
 */
@RestController
@RequestMapping("/order")
public class OrderController {
    @Autowired
    private OrderService orderService;

    /**
     * 分页查询订单
     *
     * @param queryDTO 查询条件
     * @return 分页结果
     */
    @GetMapping("/page")
    public Result<IPage<ProductionOrder>> page(@Valid OrderQueryDTO queryDTO) {
        return Result.success(orderService.pageQuery(queryDTO));
    }

}
