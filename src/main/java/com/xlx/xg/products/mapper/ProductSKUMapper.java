package com.xlx.xg.products.mapper;

import com.xlx.xg.products.entity.ProductSKU;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ProductSKUMapper {
    boolean existsBySkuCode(String skuCOde);
    void insert(ProductSKU productSKU);
}
