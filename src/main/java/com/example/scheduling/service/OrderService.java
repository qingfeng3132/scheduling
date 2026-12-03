package com.example.scheduling.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.scheduling.dto.order.OrderQueryDTO;
import com.example.scheduling.entity.ProductionOrder;

/**
 * 生产订单业务接口
 *
 * @author qingfeng
 * @date 2026/12/02
 */
public interface OrderService extends IService<ProductionOrder> {
    /**
     * 按条件分页查询订单
     *
     * @pram queryDto 查询条件
     * @return 分页结果
     */
    IPage<ProductionOrder> pageQuery(OrderQueryDTO queryDTO);

}
