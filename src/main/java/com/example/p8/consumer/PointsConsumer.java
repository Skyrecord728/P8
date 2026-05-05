package com.example.p8.consumer;

import com.example.p8.dto.OrderEvent;
import com.example.p8.mapper.PointsMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class PointsConsumer {

    private final PointsMapper pointsMapper;

    @KafkaListener(topics = "order-events", groupId = "points-group")
    public void consume(OrderEvent event, Acknowledgment ack) {
        log.info("积分消费: {}", event.getOrderNo());

        if (!pointsMapper.exists(event.getOrderNo())) {
            pointsMapper.insert(
                    event.getOrderNo(),
                    event.getUserId(),
                    event.getQuantity() * 10
            );
        }
        ack.acknowledge();
    }
}