package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.service.ProductService;
import com.example.demo.vo.ProductRequestVO;
import com.example.demo.vo.ProductResponseVO;

@RestController 
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping ("/getProductDetails/{name}")
    public ProductResponseVO getProductDetails(@PathVariable String name) {
        System.out.println(name);
        return productService.getProductDetails(name);
    }

    @PostMapping("/saveProductDetails")
    public String saveProductDetails(@RequestBody ProductRequestVO requestVO) {
        productService.saveProductDetails(requestVO);
        return "Product Details saved successfully";
    }

    @PostMapping("/updateProductDetails")
    public ProductResponseVO.ProductsVO updateProductDetails(@RequestBody ProductRequestVO requestVO) {
        return productService.updateProductDetails(requestVO);
    }
    
}
