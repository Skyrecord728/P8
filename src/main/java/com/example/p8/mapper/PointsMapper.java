package com.example.p8.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface PointsMapper {
    boolean exists(@Param("orderNo") String orderNo);
    void insert(@Param("orderNo") String orderNo,
                @Param("userId") Integer userId,
                @Param("points") Integer points);
}