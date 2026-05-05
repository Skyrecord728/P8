package com.example.p8.mapper;

import com.example.p8.entity.Order;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface OrderMapper {
    void insert(Order order);
    void updateStatus(String orderNo, String status);
}