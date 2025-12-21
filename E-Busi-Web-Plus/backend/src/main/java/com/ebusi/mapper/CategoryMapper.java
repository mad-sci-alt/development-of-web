package com.ebusi.mapper;

import com.ebusi.entity.Category;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface CategoryMapper {
    List<Category> findAll();
    Category findById(@Param("id") Long id);
    void insert(Category category);
    void update(Category category);
    void delete(@Param("id") Long id);
}

