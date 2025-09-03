package com.xlx.xg.products.entity;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ProductAttributeValue {
    private Long id;
    private Long attrId;
    private Long skuId;
    private String value;
    private Integer sort;
    private LocalDateTime createAt;
}
