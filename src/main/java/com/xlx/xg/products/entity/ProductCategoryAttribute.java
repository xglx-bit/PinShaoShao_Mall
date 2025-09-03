package com.xlx.xg.products.entity;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ProductCategoryAttribute {
    private Long id;
    private Long categoryId;
    private Long attrId;
    private Boolean isRequired;
    private Long isSkuAttr;
    private Integer sort;
    private LocalDateTime createAt;
}
