package com.atzsh.ebusiweb.controller;

import com.atzsh.ebusiweb.entity.Goods;
import com.atzsh.ebusiweb.service.GoodsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ApiController {

    @Autowired
    private GoodsService goodsService;

    @GetMapping("/goods")
    public List<Goods> getGoods() {
        return goodsService.findGoods(null);
    }
}