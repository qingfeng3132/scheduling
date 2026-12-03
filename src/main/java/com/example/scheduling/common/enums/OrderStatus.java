package com.example.scheduling.common.enums;


import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.Getter;


@Getter
public enum OrderStatus {
    PENDING(0,"待排产"),
    SCHEDULING(1,"排产中"),
    COMPLETED(2,"已完成");
    /**
     * 数据库存储值，对应tinyint
     */
    @EnumValue
    @JsonValue
    private final Integer code;
    /**
     * 中文描述
     */
    private final String desc;
    OrderStatus(Integer code,String desc){
        this.code = code;
        this.desc = desc;
    }
    /**
     * 根据code查找枚举
     * 用json反序列化（前端传0/1/2）和业务换算
     */
    @JsonCreator
    public static OrderStatus of(Integer code){
        if(code == null){
            return null;
        }
        for (OrderStatus status : values()){
            if (status.code.equals(code)){
                return status;
            }
        }
        throw new IllegalArgumentException("未知订单状态：" + code);
    }


}
