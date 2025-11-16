package com.ecom.payload;

import lombok.Data;

@Data
public class ProductDto 
{
	private Long productId;
    private String productName;
    private String image;
    private Integer quantity;
    private double price;
    private double discount;
    private double specialPrice;
    private String description;
}
