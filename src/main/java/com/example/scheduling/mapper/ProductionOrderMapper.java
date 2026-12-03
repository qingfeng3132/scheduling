package com.example.scheduling.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.scheduling.entity.ProductionOrder;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ProductionOrderMapper extends BaseMapper<ProductionOrder> {
}
