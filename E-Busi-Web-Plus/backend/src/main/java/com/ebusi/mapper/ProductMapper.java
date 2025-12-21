package com.ebusi.mapper;

import com.ebusi.entity.Product;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface ProductMapper {
    List<Product> findAll();
    List<Product> findByCategoryId(@Param("categoryId") Long categoryId);
    List<Product> searchByName(@Param("keyword") String keyword);
    Product findById(@Param("id") Long id);
    void insert(Product product);
    void update(Product product);
    void delete(@Param("id") Long id);
}

