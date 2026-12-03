package com.example.scheduling.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.scheduling.dto.order.OrderQueryDTO;
import com.example.scheduling.entity.ProductionOrder;
import com.example.scheduling.service.OrderService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import com.example.scheduling.mapper.ProductionOrderMapper;


/**
 * 生产订单业务实现
 *
 * @author qingfeng
 * @date 2026/12/02
 */
@Service
public class OrderServiceImpl extends ServiceImpl<ProductionOrderMapper, ProductionOrder> implements OrderService {
    @Override
    public IPage<ProductionOrder> pageQuery(OrderQueryDTO queryDTO) {
        Page<ProductionOrder> page = new Page<>(queryDTO.getPageNum(), queryDTO.getPageSize());
        LambdaQueryWrapper<ProductionOrder> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(StringUtils.hasText(queryDTO.getOrderNo()), ProductionOrder::getOrderNo, queryDTO.getOrderNo()).
                like(StringUtils.hasText(queryDTO.getCustomerName()), ProductionOrder::getCustomerName, queryDTO.getCustomerName()).
                eq(queryDTO.getStatus() != null, ProductionOrder::getStatus, queryDTO.getStatus()).
                orderByDesc(ProductionOrder::getCreateTime);
        return this.page(page, wrapper);
    }
}
