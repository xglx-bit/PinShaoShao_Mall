package com.xlx.xg.products.service;


import com.xlx.xg.products.DTO.ProductCURDDTO;

public interface ProductCURDService {
    ProductCURDDTO stockingShelves(ProductCURDDTO productCURDDTO,String operatorUUID);
}
