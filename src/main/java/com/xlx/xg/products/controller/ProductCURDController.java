package com.xlx.xg.products.controller;

import com.xlx.xg.common.result.CommonResult;
import com.xlx.xg.products.DTO.ProductCURDDTO;
import com.xlx.xg.products.service.ProductCURDService;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/product")
public class ProductCURDController {
    private final ProductCURDService productCURDService;
    public ProductCURDController (ProductCURDService productCURDService){
        this.productCURDService = productCURDService;
    }

    /**
     * Stocking the shelves from Mall-Admin try to add.
     * @param productCURDDTO received the admin upload data
     * @return the result about added product this time;
     */
    @PostMapping("/create-products")
    public CommonResult<?> StockTheShelves(
            @RequestBody @Valid ProductCURDDTO productCURDDTO,
            Authentication authentication
    ){
        String operatorUUID = authentication.getPrincipal().toString();
        productCURDService.stockingShelves(productCURDDTO,operatorUUID);

        return CommonResult.success();
    }
}
