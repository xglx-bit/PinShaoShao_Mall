package com.xlx.xg.products.DTO;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ProductImageDTO {
    private Integer id;
    private Integer spuId;
    private Integer sku_Id;
    private String url;
    private Integer type;
    private Integer sort;
}
