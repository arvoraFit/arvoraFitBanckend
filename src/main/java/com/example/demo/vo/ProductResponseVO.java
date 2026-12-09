package com.example.demo.vo;

import java.math.BigDecimal;
import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter 
@Setter 
public class ProductResponseVO {

    List<ProductsVO> products;

    @Getter 
    @Setter 
    public static class ProductsVO {
    private Long id;

    private String name;

    private BigDecimal price;

    private Integer quantity;

    }
    
}
