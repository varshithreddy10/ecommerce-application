package com.ecom.controller;

import com.ecom.config.GlobalApplicationConstants;
import com.ecom.entity.ProductEntity;
import com.ecom.payload.ProductDto;
import com.ecom.payload.ProductDtoResponse;
import com.ecom.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api")
public class ProductController 
{
   @Autowired
   private ProductService prodservice;
   
//   @PostMapping("/admin/categories/{categoryId}/product")
//   public ResponseEntity<ProductDto> addProduct(@RequestBody ProductDto productdto ,@PathVariable Integer categoryId)
//   {
//	   System.out.println();
//       System.out.println("printing the productdto in the  product controller");
//       System.out.println(productdto);
//	   
//	   ProductDto returnedProductDto = prodservice.addProduct(productdto, categoryId);
//	   return new ResponseEntity<>(returnedProductDto , HttpStatus.CREATED);
//   }
   
   @PostMapping("/admin/categories/{categoryId}/product")
   public ResponseEntity<ProductDto> addProduct(@RequestBody ProductDto productDTO,
                                                @PathVariable Integer categoryId)
   {
	   System.out.println();
       System.out.println("printing the productdto in the  product controller");
       System.out.println(productDTO);
	   
	   ProductDto savedProductDTO = prodservice.addProduct( productDTO ,categoryId);
       return new ResponseEntity<>(savedProductDTO, HttpStatus.CREATED);
   }
   
   @PostMapping("/admin/categories/{categoryId}")
   public ResponseEntity<String> test(@RequestBody String test,
                                                @PathVariable Integer categoryId)
   {
	   System.out.println();
       System.out.println("printing the productdto in the  product controller");
       System.out.println(test+" "+categoryId);
	   
	   return new  ResponseEntity<>(test+" "+categoryId ,HttpStatus.ACCEPTED);
   
   }
   
   @GetMapping("/public/products")
   public ResponseEntity<ProductDtoResponse> getAll()
   {
	   ProductDtoResponse productdtoresponse = prodservice.getAllProducts() ;
	   return new ResponseEntity<>(productdtoresponse, HttpStatus.OK);
   }
   
   @GetMapping("/public/categories/{categoryId}/products")
   public ResponseEntity<ProductDtoResponse> getAllProductsByCategory(@PathVariable Integer categoryId)
   {
	   ProductDtoResponse productdtoresponse = prodservice.getAllProductsByCategory(categoryId) ;
	   return new ResponseEntity<>(productdtoresponse, HttpStatus.OK);
   }
   
   @GetMapping("/public/products/keyword/{keyword}")
   public ResponseEntity<ProductDtoResponse> getAllProductsByKeyword(@PathVariable String keyword)
   {
	   
	   ProductDtoResponse productdtoresponse = prodservice.searchByProductNameKeyword(keyword) ;
	   return new ResponseEntity<>(productdtoresponse, HttpStatus.OK);
   }
   
   @GetMapping("/public/getproducts/bycategory/{categoryName}")
   public ResponseEntity<ProductDtoResponse> getProductsByCategoryName(@PathVariable String categoryName)
   {
	   
	   ProductDtoResponse productdtoresponse = prodservice.searchProductsByCategoryName(categoryName) ;
	   return new ResponseEntity<>(productdtoresponse, HttpStatus.OK);
   }
   
   
}
