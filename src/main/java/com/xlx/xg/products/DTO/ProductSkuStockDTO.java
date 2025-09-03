package com.xlx.xg.products.DTO;

import lombok.Data;

@Data
public class ProductSkuStockDTO {
    private Integer skuId;
    private Integer stock;
    private Integer reserved; // 锁定库存
    private Integer sold;
    private Integer warehouseId;// 仓库ID


}
