package com.example.demo.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.Products;

@Repository
public interface ProductsDao extends JpaRepository<Products, Long>{

    @Query(value = "SELECT * FROM products WHERE name LIKE CONCAT('%', :name, '%')" , nativeQuery = true)
    List<Products> getProductDetails(@Param("name") String name);

    @Query(value = "SELECT * FROM products WHERE id = :id", nativeQuery = true)
    Products getProductsById(@Param("id") Long id);
    
}