package com.xlx.xg.products.service.serviceImpl;

import com.xlx.xg.products.DTO.ProductCURDDTO;
import com.xlx.xg.products.DTO.ProductSKUDTO;
import com.xlx.xg.products.DTO.ProductSkuAttrValueDTO;
import com.xlx.xg.products.mapper.*;
import com.xlx.xg.products.entity.*;
import com.xlx.xg.products.service.ProductCURDService;
import com.xlx.xg.user.mapper.UserMapper;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductCURDServiceImpl implements ProductCURDService {
    private final ProductCategoryMapper productCategoryMapper;
    private final ProductSKUMapper productSKUMapper;
    private final ProductAttributeMapper productAttributeMapper;
    private final ProductAttributeValueMapper productAttributeValueMapper;
    private final ProductStockMapper productStockMapper;
    private final ProductSPUMapper productSPUMapper;

    public ProductCURDServiceImpl(
            ProductCategoryMapper productCategoryMapper,
            ProductSKUMapper productSKUMapper,
            ProductAttributeMapper productAttributeMapper,
            ProductAttributeValueMapper productAttributeValueMapper,
            ProductStockMapper productStockMapper,
            ProductSPUMapper productSPUMapper
    ) {
        this.productCategoryMapper = productCategoryMapper;
        this.productSKUMapper = productSKUMapper;
        this.productAttributeMapper = productAttributeMapper;
        this.productAttributeValueMapper = productAttributeValueMapper;
        this.productStockMapper = productStockMapper;
        this.productSPUMapper = productSPUMapper;
    }

    @Override
    public ProductCURDDTO stockingShelves(ProductCURDDTO productCURDDTO, String operatorUUID) {
        // 校验SPU基本信息
        Long spuId = productCURDDTO.getSpu().getCategory_id();
        ProductCategory productCategory = productCategoryMapper.getByCategoryId(spuId);
        if (productCategory == null || productCategory.getStatus() != true) {
            throw new IllegalArgumentException("分类不存在或不可用，请联系管理员！");
        }

        // 插入SPU


        ProductSPU newSpu = new ProductSPU();
        BeanUtils.copyProperties(productCURDDTO.getSpu(), newSpu);
        newSpu.setCreatedBy(operatorUUID);
        productSPUMapper.insert(newSpu);


        // 创建SKU
        List<ProductSKUDTO> skus = productCURDDTO.getSkus();
        for (ProductSKUDTO skuDto : skus) {
            //校验SKU code唯一
            if (productSKUMapper.existsBySkuCode(skuDto.getSku_code())) {
                throw new IllegalArgumentException("SKU Cod 已存在：" + skuDto.getSku_code());
            }

            ProductSKU newSku = new ProductSKU();
            BeanUtils.copyProperties(skuDto, newSku);
            newSku.setSpuId(newSpu.getId());
            productSKUMapper.insert(newSku);

            // 初始化库存
            ProductSkuStock skuStock = new ProductSkuStock();
            skuStock.setSkuId(newSku.getId());
            skuStock.setStock(skuDto.getStock());
            productStockMapper.insert(skuStock);


            // 绑定 SKU 属性值
            List<ProductSkuAttrValueDTO> newAttrs = skuDto.getAttributeValue();
            for (ProductSkuAttrValueDTO attrValueDTO : newAttrs) {
                // 校验是否有预设属性
                ProductAttribute attr = productAttributeMapper.selectById(attrValueDTO.getAttrId());
                if (attr == null) {
                    throw new IllegalArgumentException("属性不存在：" + attrValueDTO.getId());
                }

                // 校验是否为预设属性值
                ProductAttributeValue productAttributeValue = productAttributeValueMapper.selectById(attrValueDTO.getAttrId());
                if (productAttributeValue == null || !productAttributeValue.getAttrId().equals(attrValueDTO.getAttrId())) {
                    throw new IllegalArgumentException("属性值无效：" + attrValueDTO.getAttrId());
                }


                ProductAttributeValue newAttrValue = new ProductAttributeValue();
                newAttrValue.setSkuId(newSku.getId());
                newAttrValue.setAttrId(attr.getId());
                newAttrValue.setValue(newAttrValue.getValue());
                productAttributeValueMapper.insert(newAttrValue);
            }

        }


        return null;
    }
}
