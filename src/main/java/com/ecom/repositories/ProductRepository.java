package com.ecom.repositories;

import java.util.List;

import com.ecom.entity.CategoryEntity;
import com.ecom.entity.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;



public interface ProductRepository extends JpaRepository<ProductEntity , Long>
{

	List<ProductEntity> findByCategory(CategoryEntity category);

	List<ProductEntity> findByProductNameLikeIgnoreCase(String string);

	List<ProductEntity> findByCategoryCategoryId(Integer categoryId);

	

}
