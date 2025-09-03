package com.xlx.xg.products.mapper;

import com.xlx.xg.products.entity.ProductAttribute;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ProductAttributeMapper {
    ProductAttribute selectById(Long id);
}
