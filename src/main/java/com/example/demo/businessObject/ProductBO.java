package com.example.demo.businessObject;

import com.example.demo.vo.ProductRequestVO;
import com.example.demo.vo.ProductResponseVO;

public interface ProductBO {

    ProductResponseVO getProductDetails(String name);

    void saveProductDetails(ProductRequestVO requestVO);

    ProductResponseVO.ProductsVO updateProductDetails(ProductRequestVO requestVO);
    
} 
