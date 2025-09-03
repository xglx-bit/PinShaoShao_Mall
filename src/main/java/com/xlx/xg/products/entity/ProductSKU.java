package com.xlx.xg.products.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class ProductSKU {
    private Long id;
    private String skuCode;
    private Long spuId;
    private String title;
    private String specJson;
    private String barcode;
    private BigDecimal price;
    private BigDecimal marketPrice;
    private BigDecimal costPrice;
    private BigDecimal weight;
    private BigDecimal volume;
    private Boolean status;
    private Boolean isDefault;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private Long version;
}
