package com.ecom.repositories;

import java.util.Optional;

import com.ecom.entity.CategoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;



public interface CategoryRepository extends JpaRepository<CategoryEntity,  Integer>
{

	CategoryEntity findCategoryByCategoryName(String categoryName);

	Optional<CategoryEntity> findByCategoryName(String categoryName);
	

}
