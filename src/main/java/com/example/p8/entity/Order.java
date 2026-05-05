package com.example.p8.entity;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class Order {
    private Long id;
    private String orderNo;
    private Integer productId;
    private Integer quantity;
    private Integer userId;
    private String status;
    private LocalDateTime createTime;
}