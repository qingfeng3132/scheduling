package com.example.scheduling.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.scheduling.entity.Machine;
import com.example.scheduling.mapper.MachineMapper;
import com.example.scheduling.service.MachineService;
import org.springframework.stereotype.Service;

/**
 * 机器业务层实现
 */
@Service
public class MachineServiceImpl extends ServiceImpl<MachineMapper, Machine> implements MachineService {
}
