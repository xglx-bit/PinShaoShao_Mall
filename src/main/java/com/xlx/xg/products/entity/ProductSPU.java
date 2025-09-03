package com.xlx.xg.products.entity;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ProductSPU {
    private Long id;
    private String spu_code;
    private String title;
    private String subtitle;
    private String brand;
    private Long categoryId;
    private String summary;
    private String detail;
    private String coverImage;
    private Boolean status;
    private Boolean auditStatus;
    private Boolean isDeleted;
    private String createdBy;
    private String updatedBy;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private Integer version;
}
