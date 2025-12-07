package com.atzsh.ebusiweb.service;

import com.atzsh.ebusiweb.entity.Goods;
import com.atzsh.ebusiweb.entity.GoodsType;

import java.util.List;

public interface GoodsService {
    List<Goods> findGoods(String goodsname);
    Goods findById(Integer id);
    int saveGoods(Goods goods); // insert or update
    int deleteGoods(Integer id);
    
    List<GoodsType> findAllTypes();
    int saveType(GoodsType type);
    int deleteType(Integer id);
    GoodsType findTypeById(Integer id);
}
