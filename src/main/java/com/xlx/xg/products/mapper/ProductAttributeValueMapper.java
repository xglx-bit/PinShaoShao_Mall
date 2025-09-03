package com.xlx.xg.products.mapper;

import com.xlx.xg.products.entity.ProductAttributeValue;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ProductAttributeValueMapper {
    ProductAttributeValue selectById(Long id);
    void insert(ProductAttributeValue productAttributeValue);
}
