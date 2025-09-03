package com.xlx.xg.products.DTO;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ProductSPUDTO {
    private String spu_code;
    private String title;
    private String subtitle;
    private String brand;
    private Long category_id;
    private String summary;
    private String detail;
    private String cover_image;
    private Boolean status;
    private Boolean audit_status;
    private Boolean is_deleted;
    private String created_by;
    private String updated_by;
    private LocalDateTime created_at;
    private LocalDateTime updated_at;
}
