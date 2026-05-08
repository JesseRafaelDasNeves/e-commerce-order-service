package com.example.order.listeners;

import com.example.order.events.ProductCreatedEvent;
import com.example.order.config.RabbitMQConfig;
import com.example.order.useCases.CreateProductUseCase;
import com.example.order.models.Product;
import lombok.extern.slf4j.Slf4j;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class ProductCreatedListener {

    @Autowired
    private CreateProductUseCase createProductUseCase;

    @RabbitListener(queues = RabbitMQConfig.QUEUE)
    public void onProductCreated(ProductCreatedEvent event) {
        log.info("### Produto recebido de Catalog Service: ID={}, Nome={}, Preço={}",
                event.getId(), event.getName(), event.getPrice());

        Product product = event.toProduct();
        createProductUseCase.execute(product);
    }
}
