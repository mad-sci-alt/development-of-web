package com.atzsh.ebusiweb.service.impl;

import com.atzsh.ebusiweb.entity.Goods;
import com.atzsh.ebusiweb.entity.GoodsType;
import com.atzsh.ebusiweb.mapper.GoodsMapper;
import com.atzsh.ebusiweb.mapper.GoodsTypeMapper;
import com.atzsh.ebusiweb.service.GoodsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GoodsServiceImpl implements GoodsService {

    @Autowired
    private GoodsMapper goodsMapper;
    
    @Autowired
    private GoodsTypeMapper goodsTypeMapper;

    @Override
    public List<Goods> findGoods(String goodsname) {
        return goodsMapper.findGoods(goodsname);
    }

    @Override
    public Goods findById(Integer id) {
        return goodsMapper.findById(id);
    }

    @Override
    public int saveGoods(Goods goods) {
        if (goods.getId() == null) {
            return goodsMapper.insert(goods);
        } else {
            return goodsMapper.update(goods);
        }
    }

    @Override
    public int deleteGoods(Integer id) {
        return goodsMapper.delete(id);
    }

    @Override
    public List<GoodsType> findAllTypes() {
        return goodsTypeMapper.findAll();
    }

    @Override
    public int saveType(GoodsType type) {
        if (type.getId() == null) {
            return goodsTypeMapper.insert(type);
        } else {
            return goodsTypeMapper.update(type);
        }
    }

    @Override
    public int deleteType(Integer id) {
        return goodsTypeMapper.delete(id);
    }
    
    @Override
    public GoodsType findTypeById(Integer id) {
        return goodsTypeMapper.findById(id);
    }
}
