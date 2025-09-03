package com.xlx.xg.products.mapper;

import com.xlx.xg.products.entity.ProductCategory;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ProductCategoryMapper {
    ProductCategory getByCategoryId(Long categoryId);

}
