package com.ecom.service;


import com.ecom.payload.ProductDto;
import com.ecom.payload.ProductDtoResponse;

public interface ProductService
{
	public ProductDto addProduct(ProductDto productdto , Integer categoryId);

	public ProductDtoResponse getAllProducts();

	public ProductDtoResponse getAllProductsByCategory(Integer categoryId);


	public ProductDtoResponse searchByProductNameKeyword(String keyword);

	public ProductDtoResponse searchProductsByCategoryName(String categoryName);



	

	

}
