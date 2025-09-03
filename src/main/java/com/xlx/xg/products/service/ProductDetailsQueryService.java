package com.xlx.xg.products.service;


import com.xlx.xg.products.entity.ProductCategory;

public interface ProductDetailsQueryService {
    ProductCategory getCategory(Long categoryId);
}
