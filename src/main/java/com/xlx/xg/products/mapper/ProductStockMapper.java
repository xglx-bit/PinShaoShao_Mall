package com.xlx.xg.products.mapper;

import com.xlx.xg.products.entity.ProductSkuStock;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ProductStockMapper {
    void insert(ProductSkuStock productSkuStock);
}
