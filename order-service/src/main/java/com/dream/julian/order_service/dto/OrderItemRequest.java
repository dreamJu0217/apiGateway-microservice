package com.dream.julian.order_service.dto;

import lombok.Data;

@Data
public class OrderItemRequest {
    private Long productId;
    private Long variantId;
    private Integer productQuantity;
    private double productPrice;
    private double discountAmount;
}
