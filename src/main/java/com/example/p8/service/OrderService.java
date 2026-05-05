package com.example.p8.service;

import com.example.p8.dto.OrderEvent;
import com.example.p8.entity.Order;
import com.example.p8.mapper.OrderMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderMapper orderMapper;
    private final KafkaTemplate<String, OrderEvent> kafkaTemplate;

    @Transactional
    public String createOrder(Integer productId, Integer quantity, Integer userId) {

        String orderNo = UUID.randomUUID().toString();

        Order order = new Order();
        order.setOrderNo(orderNo);
        order.setProductId(productId);
        order.setQuantity(quantity);
        order.setUserId(userId);
        order.setStatus("PENDING");

        orderMapper.insert(order);

        OrderEvent event = new OrderEvent();
        event.setOrderNo(orderNo);
        event.setProductId(productId);
        event.setQuantity(quantity);
        event.setUserId(userId);

        kafkaTemplate.send("order-events", orderNo, event);

        orderMapper.updateStatus(orderNo, "PROCESSED");
        return orderNo;
    }
}