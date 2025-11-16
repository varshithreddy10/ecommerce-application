package com.ecom.service;

import com.ecom.entity.CategoryEntity;
import com.ecom.mapping.CategoryMapping;
import com.ecom.payload.CategoryDto;
import com.ecom.payload.CategoryDtoResponse;

import java.util.List;



public interface CategoryService 
{
	   public CategoryDtoResponse getAllCategories(Integer pageNumber , Integer pageSize , String sortBy , String SortOrder);
	   public CategoryDto addNewCategory(CategoryDto categorydto);
	   public CategoryDto deleteCategory(Integer CategoryId);
	   public CategoryMapping<CategoryEntity,String , Boolean > updateCategoryName(CategoryDto newcategoryDtoObj, Integer categoryId);
       public CategoryDtoResponse addBulkNewCategories(List<CategoryDto> buldCategoryDtos);
}
