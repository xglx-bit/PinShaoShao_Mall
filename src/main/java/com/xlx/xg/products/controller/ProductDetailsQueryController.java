package com.xlx.xg.products.controller;

import com.xlx.xg.common.result.CommonResult;
import com.xlx.xg.products.entity.ProductCategory;
import com.xlx.xg.products.service.ProductDetailsQueryService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/api/product/query/")
public class ProductDetailsQueryController {

   private final ProductDetailsQueryService productDetailsQueryService;
   private ProductDetailsQueryController(ProductDetailsQueryService productDetailsQueryService){
       this.productDetailsQueryService = productDetailsQueryService;
   }


    /**
     *
     * @return product-attribute
     */
    @GetMapping("/product-category")
    public CommonResult<?> getCategory(@RequestBody Long categoryId ){
        ProductCategory result =  productDetailsQueryService.getCategory(categoryId);
        return CommonResult.success(result);
    }
}
