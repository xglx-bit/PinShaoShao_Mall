package com.xlx.xg.products.DTO;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ProductSkuAttrValueDTO {
    private Long id;
    private Long attrId;
    private String value;
    private Integer sort;
    private LocalDateTime createAt;
}
