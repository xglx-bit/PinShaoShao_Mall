package com.xlx.xg.products.entity;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ProductAttribute {
    private Long id;
    private String name;
    private String valueType;
    private LocalDateTime createAt;
}
