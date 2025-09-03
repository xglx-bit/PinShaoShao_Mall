package com.xlx.xg.products.DTO;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class ProductSKUDTO {
    private Long id;
    private String sku_code;
    private Long spu_id;
    private String title;
    private String spec_json;
    private String barcode;
    private BigDecimal price;
    private BigDecimal market_price;
    private BigDecimal cost_price;
    private BigDecimal weight;
    private BigDecimal volume;
    private Integer stock;
    private Boolean status;
    private Boolean is_default;
    private LocalDateTime created_at;
    private LocalDateTime updated_at;

    private List<ProductSkuAttrValueDTO> attributeValue;
}
