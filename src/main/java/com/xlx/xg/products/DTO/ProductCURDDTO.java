package com.xlx.xg.products.DTO;

import lombok.Data;

import java.util.List;

@Data
public class ProductCURDDTO {
    private ProductSPUDTO spu;
    private List<ProductSKUDTO> skus;
    private List<ImageUploadDTO> images;
}
