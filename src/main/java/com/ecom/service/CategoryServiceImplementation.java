package com.ecom.service;


import java.util.List;
import java.util.Optional;

import com.ecom.entity.CategoryEntity;
import com.ecom.exceptions.ApiGenericException;
import com.ecom.exceptions.ResourceNotFoundException;
import com.ecom.mapping.CategoryMapping;
import com.ecom.payload.CategoryDto;
import com.ecom.payload.CategoryDtoResponse;
import com.ecom.repositories.CategoryRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;



@Service
public class CategoryServiceImplementation implements CategoryService
{
	//	private List<CategoryEntity> allCategories = new ArrayList<>();
	//    private String name = "CAT";
	//	private Integer num = 1;
	
	@Autowired
	private CategoryRepository catrepository;
	
    @Autowired
	private ModelMapper modelmapper;
    
	@Override
	public CategoryDtoResponse getAllCategories(Integer pageNumber , Integer pageSize , String sortBy , String sortOrder)
	{
	

		Sort sortByAndOrder = sortOrder.equalsIgnoreCase("asc")
						                ? Sort.by(sortBy).ascending()
						                : Sort.by(sortBy).descending();
		
		Pageable pageConfig = PageRequest.of(pageNumber, pageSize , sortByAndOrder);
		
		
		Page<CategoryEntity> categoryPage = catrepository.findAll(pageConfig);
		List<CategoryEntity> categories = categoryPage.getContent();
		List<CategoryDto> categoryDtos = categories.stream()
				                                   .map(category -> modelmapper.map(category, CategoryDto.class))
				                                   .toList();
		CategoryDtoResponse catdtoresp = new CategoryDtoResponse();
		catdtoresp.setContent(categoryDtos);
		
		//setting up the metadata of the page that we are sending like pagenumber , size , total pages etc
		
	    catdtoresp.setPageNumber(categoryPage.getNumber() + 1 ); // returns page number user is viewing
	    catdtoresp.setPageSize(categoryPage.getSize()); // returns total number of elements in the page user is viewing
	    catdtoresp.setTotalPages(categoryPage.getTotalPages()); // returns total number of pages available to view
	    catdtoresp.setNoOfElementsInEachPage(categoryPage.getNumberOfElements()); // returns total number of elements in each page
		catdtoresp.setFirstPage(categoryPage.isFirst()); // returns true if the page is first page or else returns false
		catdtoresp.setLastPage(categoryPage.isLast());   // returns true if the page is last page or else return false 
		return catdtoresp;
	}

	@Override
	public CategoryDto addNewCategory(CategoryDto categorydto) 
	{	    

		//converting from Dto to entity
		CategoryEntity category = modelmapper.map(categorydto , CategoryEntity.class);
		//validation to check if the client is adding same category twice
		
		CategoryEntity savedCategory = catrepository.findCategoryByCategoryName(category.getCategoryName());
		
		if(savedCategory != null) throw new ApiGenericException("Category with name "+savedCategory.getCategoryName()+" already present");
		
		CategoryEntity updatedcategory = catrepository.save(category);
		
		//converting entity to Dto
		CategoryDto categoryConvertedToDto = modelmapper.map(updatedcategory, CategoryDto.class);
		
		return categoryConvertedToDto ;
	}

	@Override
	public CategoryDto deleteCategory(Integer categoryId) 
	{		
		
		Optional<CategoryEntity> optobj = catrepository.findById(categoryId);
		
		if(optobj.isEmpty()) throw new ResourceNotFoundException("Category","CategoryId",categoryId);
		
		CategoryEntity category = optobj.get();
		CategoryDto categorydtoobj = modelmapper.map(category, CategoryDto.class);
		
		catrepository.deleteById(categoryId);
		return categorydtoobj;
	}

	@Override
	public CategoryMapping<CategoryEntity, String, Boolean> updateCategoryName(CategoryDto newcategorydtoObj, Integer categoryId)
	{
        Optional<CategoryEntity> optobj = catrepository.findById(categoryId);
		

		if(optobj.isEmpty())  throw new ResourceNotFoundException("Category","CategoryId",categoryId);
		
		CategoryEntity newCategoryObj = modelmapper.map(newcategorydtoObj, CategoryEntity.class);

		CategoryEntity oldcategoryobj = optobj.get();
		oldcategoryobj.setCategoryName(newCategoryObj.getCategoryName());
		
		CategoryEntity updatedcategoryobj =catrepository.save(oldcategoryobj);
		return new CategoryMapping<>(updatedcategoryobj , " updated ", true);
		
	}

	@Override
	public CategoryDtoResponse addBulkNewCategories(List<CategoryDto> buldCategoryDtos) 
	{
		List<CategoryEntity> categories = buldCategoryDtos.stream()
				                                          .map(categoryDto -> modelmapper.map(categoryDto, CategoryEntity.class))
				                                          .toList();
		List<CategoryEntity> updatedcategories = catrepository.saveAll(categories);
		
		List<CategoryDto> updatedCategoryDtos = updatedcategories.stream()
				                                                 .map(category -> modelmapper.map(category, CategoryDto.class))
				                                                 .toList();
		
		CategoryDtoResponse catdtoresp = new CategoryDtoResponse();
		catdtoresp.setContent(updatedCategoryDtos);
		
		return catdtoresp;
	}

}
