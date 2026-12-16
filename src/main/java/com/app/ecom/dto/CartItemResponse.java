package com.app.ecom.dto;

import lombok.Data;

@Data
public class CartItemResponse{
    private Long productId;
    private Integer quantity;
}

