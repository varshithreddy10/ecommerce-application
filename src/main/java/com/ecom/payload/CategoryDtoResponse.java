package com.ecom.payload;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class CategoryDtoResponse 
{
   private List<CategoryDto> content ;
   private Integer pageNumber;
   private Integer pageSize;
   private Integer NoOfElementsInEachPage;
   private Integer totalPages;
   private boolean isFirstPage;
   private boolean isLastPage;
   
   
}
