package com.ebusi.mapper;

import com.ebusi.entity.Favorite;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface FavoriteMapper {
    List<Favorite> findByUserId(@Param("userId") Long userId);
    Favorite findByUserIdAndProductId(@Param("userId") Long userId, @Param("productId") Long productId);
    void insert(Favorite favorite);
    void delete(@Param("id") Long id);
    void deleteByUserIdAndProductId(@Param("userId") Long userId, @Param("productId") Long productId);
}

