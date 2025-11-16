package com.ecom.controller;

import java.util.List;

import com.ecom.config.GlobalApplicationConstants;
import com.ecom.entity.CategoryEntity;
import com.ecom.mapping.CategoryMapping;
import com.ecom.payload.CategoryDto;
import com.ecom.payload.CategoryDtoResponse;
import com.ecom.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


import jakarta.validation.Valid;

@RestController
@RequestMapping("/api")
public class CategoryController 
{
	@Autowired
	private CategoryService categoryservice;
	
	@GetMapping("/public/categories")
	public ResponseEntity<CategoryDtoResponse> getAllCategories(
			                                                      @RequestParam( name = "pageNumber" , defaultValue = GlobalApplicationConstants.pageNumber , required = false) Integer pageNumber ,
			                                                      @RequestParam( name = "pageSize"   , defaultValue = GlobalApplicationConstants.pageSize   , required = false) Integer pageSize   ,
	                                                              @RequestParam( name = "sortBy"     , defaultValue = GlobalApplicationConstants.sortBy     , required = false) String sortBy      ,
			                                                      @RequestParam( name = "sortOrder"  , defaultValue = GlobalApplicationConstants.sortOrder  , required = false) String sortOrder
			                                                   )
	{ 
		// CategoryDtoResponse allcategoryDto = categoryservice.getAllCategories();
		// return new ResponseEntity<>(allcategoryDto,HttpStatus.OK);
		CategoryDtoResponse catdtoresp = categoryservice.getAllCategories(pageNumber , pageSize , sortBy , sortOrder);
		
		return new ResponseEntity<>(catdtoresp ,HttpStatus.OK);
		
		
		
	}
    
	@PostMapping("/public/categories")
	public ResponseEntity<CategoryDto> createCategory(@Valid @RequestBody CategoryDto categorydto)
	{         
		CategoryDto returnedCategoryDto = categoryservice.addNewCategory(categorydto);
		
		return new ResponseEntity<>(returnedCategoryDto,HttpStatus.CREATED);
	}
	
	@PostMapping("/public/categories/bulk")
	public ResponseEntity<CategoryDtoResponse> createCategory(@Valid @RequestBody List<CategoryDto> categorydto)
	{         
		CategoryDtoResponse catdtoresp = categoryservice.addBulkNewCategories(categorydto);
		
		return new ResponseEntity<>(catdtoresp,HttpStatus.CREATED);
	}
	
	@DeleteMapping("/public/categories/{categoryId}")
	public ResponseEntity<CategoryDto> deleteCategory(@PathVariable Integer categoryId)
	{

		CategoryDto categorydtoObj = categoryservice.deleteCategory(categoryId);
		
		return new ResponseEntity<>(categorydtoObj , HttpStatus.OK);
	}
	
	@PutMapping("/public/categories/{categoryId}")
	public ResponseEntity<CategoryMapping<CategoryEntity, String , Boolean>> updateCategory(@RequestBody CategoryDto categorydto, @PathVariable Integer categoryId)
	{
		CategoryMapping<CategoryEntity ,String , Boolean> mapping = categoryservice.updateCategoryName(categorydto, categoryId);
		if(mapping.getThird())
		{
			return new ResponseEntity<>( mapping, HttpStatus.OK);
		}
		return new ResponseEntity<>(mapping , HttpStatus.BAD_GATEWAY);
	}

}
