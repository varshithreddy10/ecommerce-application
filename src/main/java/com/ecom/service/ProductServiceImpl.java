package com.ecom.service;

import java.util.List;

import com.ecom.entity.CategoryEntity;
import com.ecom.entity.ProductEntity;
import com.ecom.exceptions.ResourceNotFoundException;
import com.ecom.payload.ProductDto;
import com.ecom.payload.ProductDtoResponse;
import com.ecom.repositories.CategoryRepository;
import com.ecom.repositories.ProductRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;



@Service
public class ProductServiceImpl implements ProductService
{
	@Autowired
	private ModelMapper modelmapper;
    @Autowired
    private CategoryRepository catrepository;
    
    @Autowired
    private ProductRepository prodrepository;
    
	@Override
	public ProductDto addProduct(ProductDto productdto, Integer categoryId)
	{
		
		System.out.println();
        System.out.println("printing the productdto before converting");
        System.out.println(productdto);
        
		//fist check if the category is present with categoryid or not
		
		CategoryEntity category =catrepository.findById(categoryId)
				 .orElseThrow(() -> new ResourceNotFoundException("category","categoryId",+categoryId));
		
		
		//second convet the procuctDto to the Productentity
		
		ProductEntity product = modelmapper.map(productdto , ProductEntity.class);
		
		// third add categoryEntity object to the productEntity
		
		product.setCategory(category);
		product.setDescription(productdto.getDescription());
		product.setProductName(productdto.getProductName());
		
		product.setImage("default.png");
        
        double specialPrice = product.getPrice() -
                ((product.getDiscount() * 0.01) * product.getPrice());
        product.setSpecialPrice(specialPrice);
        
        // save the updated procudt to the repository
        System.out.println();
        System.out.println("printing the productentity before saving");
        System.out.println(product);
        ProductEntity savedProduct = prodrepository.save(product);
        
        
        System.out.println();
        System.out.println("printing the productentity after saving");
        System.out.println(product);
        
        // convert the productentity to the productDto
        
        ProductDto returningproductDto = modelmapper.map(savedProduct, ProductDto.class);
        
        System.out.println();
        System.out.println("printing the productDto before returning");
        System.out.println(product);
        
		return returningproductDto;
	}

	@Override
	public ProductDtoResponse getAllProducts()
	{
		
		List<ProductEntity> productentities = prodrepository.findAll();
		List<ProductDto> productdtos = productentities.stream()
		               .map(productEntity ->modelmapper.map(productEntity, ProductDto.class))
		               .toList();		
		ProductDtoResponse productdtoresponse = new ProductDtoResponse();
		productdtoresponse.setProducts(productdtos);
		
		return productdtoresponse;
	}

	@Override
	public ProductDtoResponse getAllProductsByCategory(Integer categoryId) 
	{
		
		CategoryEntity category = catrepository.findById(categoryId)
				.orElseThrow(() -> new ResourceNotFoundException("category","categoryid",+categoryId));
		
		List<ProductEntity> allproducts = prodrepository.findByCategory(category);
		
		List<ProductDto> allproductdtos = allproducts.stream()
		           .map(product -> modelmapper.map(product, ProductDto.class))
		           .toList();
	  
		 ProductDtoResponse productdtoresponse = new ProductDtoResponse();
		 productdtoresponse.setProducts(allproductdtos);
		return productdtoresponse;
	}

	@Override
	public ProductDtoResponse searchByProductNameKeyword(String keyword) 
	{
		
		List<ProductEntity> allproducts = prodrepository.findByProductNameLikeIgnoreCase('%' + keyword + '%');
		List<ProductDto> allproductdtos =  allproducts.stream()
				                                      .map(product -> modelmapper.map(product, ProductDto.class))
				                                      .toList();
		
		ProductDtoResponse productdtoresponse =new ProductDtoResponse();
		productdtoresponse.setProducts(allproductdtos);
		return productdtoresponse;
	}

	@Override
	public ProductDtoResponse searchProductsByCategoryName(String categoryName) 
	{
				
		CategoryEntity category = catrepository.findByCategoryName(categoryName)
                                  .orElseThrow(() -> new ResourceNotFoundException("Category", "categoryName", categoryName));
		        		
		
		List<ProductEntity> allproducts = prodrepository.findByCategoryCategoryId(category.getCategoryId());
		
		List<ProductDto> productdtos = allproducts.stream()
				                                  .map(product -> modelmapper.map(product , ProductDto.class))
				                                  .toList();
		
		ProductDtoResponse productdtoresponse = new ProductDtoResponse();
		productdtoresponse.setProducts(productdtos);
		
		return productdtoresponse;
	}
}
