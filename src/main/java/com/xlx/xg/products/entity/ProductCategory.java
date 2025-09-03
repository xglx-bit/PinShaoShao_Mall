package com.xlx.xg.products.entity;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ProductCategory {
    private Long id;
    private  String  code;
    private String name;
    private Long parentId;
    private Long level;
    private String path;
    private Boolean status;
    private Integer sort;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
