package com.xlx.xg.products.entity;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ProductImage {
    private Integer id;
    private Integer spuId;
    private Integer sku_Id;
    private String url;
    private Integer type;
    private Integer sort;
    private LocalDateTime createdAt;
}
