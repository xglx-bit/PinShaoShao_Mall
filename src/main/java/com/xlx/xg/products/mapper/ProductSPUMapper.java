package com.xlx.xg.products.mapper;

import com.xlx.xg.products.entity.ProductSPU;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ProductSPUMapper {
    void insert(ProductSPU productSPU);
}
