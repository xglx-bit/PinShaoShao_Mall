package com.xlx.xg.products.entity;

import lombok.Data;

import java.sql.Timestamp;
import java.time.LocalDateTime;

@Data
public class ProductSkuStock {
    private Long skuId;
    private Integer stock;
    private Integer reserved;
    private Integer sold;
    private Integer warehouseId;
    private Timestamp lastInSync;
    private Integer version;
    private LocalDateTime updatedAt;
}
