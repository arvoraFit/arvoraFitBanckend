package com.example.demo.service;

import com.example.demo.vo.ProductRequestVO;
import com.example.demo.vo.ProductResponseVO;

public interface ProductService {

    ProductResponseVO getProductDetails(String name);

    void saveProductDetails(ProductRequestVO requestVO);

    ProductResponseVO.ProductsVO updateProductDetails(ProductRequestVO requestVO);

} 
