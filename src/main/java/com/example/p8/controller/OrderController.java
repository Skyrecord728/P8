package com.example.p8.controller;

import com.example.p8.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public String create(@RequestParam Integer productId,
                         @RequestParam Integer quantity,
                         @RequestParam Integer userId) {
        return orderService.createOrder(productId, quantity, userId);
    }
}