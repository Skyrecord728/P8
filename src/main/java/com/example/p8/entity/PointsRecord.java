package com.example.p8.entity;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class PointsRecord {
    private Long id;
    private String orderNo;
    private Integer userId;
    private Integer points;
    private LocalDateTime createTime;
}