package com.example.order.listeners;

import com.example.order.events.ProductCreatedEvent;
import com.example.order.config.RabbitMQConfig;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class ProductCreatedListener {

    @RabbitListener(queues = RabbitMQConfig.QUEUE)
    public void onProductCreated(ProductCreatedEvent event) {
        log.info("### JAVA SERVICE ### Produto recebido do C#: ID={}, Nome={}, Preço={}", 
            event.getId(), event.getName(), event.getPrice());
    }
}
