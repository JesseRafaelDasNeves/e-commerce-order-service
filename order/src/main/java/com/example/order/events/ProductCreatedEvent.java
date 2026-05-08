package com.example.order.events;

import java.time.LocalDateTime;
import java.util.UUID;

import com.example.order.models.Product;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductCreatedEvent {
    private UUID id;
    private String name;
    private String description;
    private Long price;

    public Product toProduct() {
        Product product = new Product();
        product.setExternalId(this.id);
        product.setName(this.name);
        product.setPrice(this.price);
        product.setDescription(this.description);
        product.setCreatedAt(LocalDateTime.now());
        product.setUpdatedAt(LocalDateTime.now());
        return product;
    }
}
