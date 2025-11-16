package com.ecom.mapping;

import lombok.Data;

@Data
public class CategoryMapping<K,V,M>
{
	   private K first;
	   private V second;
	   private M third;
	   public CategoryMapping(K first, V second , M third) 
	   {
		this.first = first;
		this.second = second;
		this.third=third;
	   }
}

