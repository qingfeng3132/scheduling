package com.example.scheduling.controller;


import com.example.scheduling.common.Result;
import com.example.scheduling.entity.Machine;
import com.example.scheduling.service.MachineService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 机器管理接口
 */
@RestController
@RequestMapping("/machine")
public class MachineController {
    @Autowired
    private MachineService machineService;
    /**
     * 新增机器
     */
    @PostMapping
    public Result<Void> save(@RequestBody Machine machine){
        machineService.save(machine);
        return Result.success();
    }
    /**
     * 删除机器
     */
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id){
        machineService.removeById(id);
        return Result.success();
    }
    /**
     * 修改机器
     */
    @PutMapping
    public Result<Void> update(@RequestBody Machine machine){
       machineService.updateById(machine);
       return Result.success();

    }
    /**
     * 查询所有机器
     */
    @GetMapping("/list")
    public Result<List<Machine>> list(){
        return Result.success(machineService.list());

    }
    /**
     * 按照id查询单个机器
     */
    @GetMapping("/{id}")
    public Result<Machine> getById(@PathVariable Long id){
        return Result.success(machineService.getById(id));
        
    }

}
