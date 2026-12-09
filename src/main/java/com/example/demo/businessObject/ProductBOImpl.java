package com.example.demo.businessObject;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.dao.ProductsDao;
import com.example.demo.entity.Products;
import com.example.demo.vo.ProductRequestVO;
import com.example.demo.vo.ProductResponseVO;
import com.example.demo.vo.ProductResponseVO.ProductsVO;


@Service 
public class ProductBOImpl implements ProductBO {

    @Autowired 
    private final ProductsDao productsDao;

    public ProductBOImpl(ProductsDao productsDao) {
        this.productsDao = productsDao;
    }

    @Override 
    public ProductResponseVO getProductDetails(String name) {
        List<Products> products = productsDao.getProductDetails(name);
        return convertProductToVO(products);
    }

    private ProductResponseVO convertProductToVO(List<Products> products ) {
        ProductResponseVO productResponseVO = new ProductResponseVO();
        List<ProductsVO> productsVOs = new ArrayList<>();
        for(Products p : products) {
            ProductResponseVO.ProductsVO productsVO = new ProductResponseVO.ProductsVO();
            productsVO.setId(p.getId());
            productsVO.setName(p.getName());
            productsVO.setPrice(p.getPrice());
            productsVO.setQuantity(p.getQuantity());
            productsVOs.add(productsVO);
        }
        productResponseVO.setProducts(productsVOs);
        return productResponseVO;

    }

    @Override 
    public void saveProductDetails(ProductRequestVO requestVO) {
        Products products = new Products();
        products.setName(requestVO.getName());
        products.setPrice(requestVO.getPrice());
        products.setQuantity(requestVO.getQuantity());

        productsDao.save(products);
    }

    @Override 
    public ProductResponseVO.ProductsVO updateProductDetails(ProductRequestVO requestVO) {
        Products product = productsDao.getProductsById(requestVO.getId());
        if(requestVO.getName()!=null && requestVO.getName()!="")
        product.setName(requestVO.getName());
        if(requestVO.getPrice()!=null)
        product.setPrice(requestVO.getPrice());
        if(requestVO.getQuantity()!=null)
        product.setQuantity(requestVO.getQuantity());

        productsDao.save(product);

        return convertProductsToResponseVO(product);
    }

    private ProductResponseVO.ProductsVO convertProductsToResponseVO(Products products) {
        ProductResponseVO.ProductsVO productsVO = new ProductsVO();
        productsVO.setId(products.getId());
        productsVO.setName(products.getName());
        productsVO.setPrice(products.getPrice());
        productsVO.setQuantity(products.getQuantity());
        return productsVO;
    }
    
}
