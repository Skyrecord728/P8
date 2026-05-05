package com.example.p8.consumer;

import com.example.p8.dto.OrderEvent;
import com.example.p8.mapper.StockMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class StockConsumer {

    private final StockMapper stockMapper;

    @KafkaListener(topics = "order-events", groupId = "stock-group", concurrency = "2")
    public void consume(OrderEvent event, Acknowledgment ack) {
        log.info("库存消费: {}", event.getOrderNo());

        int rows = stockMapper.decreaseStock(event.getProductId(), event.getQuantity());
        if (rows == 0) {
            log.warn("库存不足: {}", event.getOrderNo());
        }
        ack.acknowledge();
    }
}