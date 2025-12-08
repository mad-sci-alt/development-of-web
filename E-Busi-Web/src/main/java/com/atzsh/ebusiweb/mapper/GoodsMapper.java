package com.atzsh.ebusiweb.mapper;

import com.atzsh.ebusiweb.entity.Goods;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface GoodsMapper {
    List<Goods> findGoods(@Param("goodsname") String goodsname);
    
    Goods findById(Integer id);
    
    int insert(Goods goods);
    
    int update(Goods goods);

    int decreaseStock(@Param("id") Integer id, @Param("quantity") Integer quantity);
    
    int delete(Integer id);
}
