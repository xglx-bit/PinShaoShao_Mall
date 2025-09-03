package com.xlx.xg.products.DTO;

import lombok.Data;

import java.time.LocalDateTime;


@Data
public class ImageUploadDTO {
    private Integer spu_id;
    private Integer sku_id;
    private String url;
    private Integer type;
    private Integer sort;
    private LocalDateTime created_at;
}
