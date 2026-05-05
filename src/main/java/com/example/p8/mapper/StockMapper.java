package com.example.p8.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface StockMapper {
    int decreaseStock(@Param("pid") Integer productId,
                      @Param("qty") Integer quantity);
}