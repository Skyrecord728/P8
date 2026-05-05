package com.example.p8.dto;

import lombok.Data;
import java.io.Serializable;

@Data
public class OrderEvent implements Serializable {
    private String orderNo;
    private Integer productId;
    private Integer quantity;
    private Integer userId;
}