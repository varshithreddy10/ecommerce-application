package com.ecom.payload;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;


@Data
public class CategoryDto 
{
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer categoryId;   // Primary key column
    
    @NotBlank
    @Size(min = 2, message = "Category name must contain atleast 2 characters")
    private String categoryName;
}
