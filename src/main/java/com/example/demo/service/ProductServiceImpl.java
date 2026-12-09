package com.example.demo.service;

import org.springframework.stereotype.Service;
import com.example.demo.businessObject.ProductBO;
import com.example.demo.vo.ProductRequestVO;
import com.example.demo.vo.ProductResponseVO;

@Service 
public class ProductServiceImpl implements ProductService{
    private final ProductBO productBO;

    public ProductServiceImpl(ProductBO productBO) {
        this.productBO = productBO;
    }

    @Override 
    public ProductResponseVO getProductDetails(String name) {
        return productBO.getProductDetails(name);
    }

    @Override 
    public void saveProductDetails(ProductRequestVO requestVO) {
        productBO.saveProductDetails(requestVO);
    }

    @Override 
    public ProductResponseVO.ProductsVO updateProductDetails(ProductRequestVO requestVO) {
        return productBO.updateProductDetails(requestVO);
    }

}
