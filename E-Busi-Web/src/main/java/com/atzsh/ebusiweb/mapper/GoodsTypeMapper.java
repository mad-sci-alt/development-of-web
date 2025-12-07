package com.atzsh.ebusiweb.mapper;

import com.atzsh.ebusiweb.entity.GoodsType;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface GoodsTypeMapper {
    @Select("SELECT * FROM goods_type")
    List<GoodsType> findAll();

    @Insert("INSERT INTO goods_type(typename) VALUES(#{typename})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(GoodsType goodsType);

    @Update("UPDATE goods_type SET typename = #{typename} WHERE id = #{id}")
    int update(GoodsType goodsType);

    @Delete("DELETE FROM goods_type WHERE id = #{id}")
    int delete(Integer id);
    
    @Select("SELECT * FROM goods_type WHERE id = #{id}")
    GoodsType findById(Integer id);
}
