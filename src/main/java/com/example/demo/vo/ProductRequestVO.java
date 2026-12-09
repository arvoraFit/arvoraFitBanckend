package com.example.demo.vo;

import java.math.BigDecimal;

import lombok.Getter;
import lombok.Setter;

@Getter 
@Setter 
public class ProductRequestVO {
    private Long id;

    private String name;

    private BigDecimal price;

    private Integer quantity;

}
