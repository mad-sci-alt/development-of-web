package com.atzsh.ebusiweb.controller;

import com.atzsh.ebusiweb.entity.Goods;
import com.atzsh.ebusiweb.entity.GoodsType;
import com.atzsh.ebusiweb.service.GoodsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminGoodsController {

    @Autowired
    private GoodsService goodsService;

    // Goods Management
    @GetMapping("/selectGoods")
    public String selectGoods(Model model, @RequestParam(required = false) String goodsname) {
        List<Goods> goodsList = goodsService.findGoods(goodsname);
        model.addAttribute("goodsList", goodsList);
        return "admin/selectGoods";
    }

    @GetMapping("/addGoods")
    public String addGoodsPage(Model model) {
        model.addAttribute("types", goodsService.findAllTypes());
        model.addAttribute("goods", new Goods());
        return "admin/addGoods";
    }
    
    @GetMapping("/editGoods/{id}")
    public String editGoodsPage(@PathVariable Integer id, Model model) {
        model.addAttribute("types", goodsService.findAllTypes());
        model.addAttribute("goods", goodsService.findById(id));
        return "admin/addGoods";
    }

    @PostMapping("/saveGoods")
    public String saveGoods(Goods goods) {
        goodsService.saveGoods(goods);
        return "redirect:/admin/selectGoods";
    }

    @GetMapping("/deleteGoods/{id}")
    public String deleteGoods(@PathVariable Integer id) {
        goodsService.deleteGoods(id);
        return "redirect:/admin/selectGoods";
    }

    // Goods Type Management
    @GetMapping("/selectGoodsType")
    public String selectGoodsType(Model model) {
        List<GoodsType> typeList = goodsService.findAllTypes();
        model.addAttribute("typeList", typeList);
        return "admin/selectGoodsType";
    }

    @GetMapping("/addGoodsType")
    public String addGoodsTypePage(Model model) {
        model.addAttribute("goodsType", new GoodsType());
        return "admin/addGoodsType";
    }
    
    @GetMapping("/editGoodsType/{id}")
    public String editGoodsTypePage(@PathVariable Integer id, Model model) {
        model.addAttribute("goodsType", goodsService.findTypeById(id));
        return "admin/addGoodsType";
    }

    @PostMapping("/saveGoodsType")
    public String saveGoodsType(GoodsType goodsType) {
        goodsService.saveType(goodsType);
        return "redirect:/admin/selectGoodsType";
    }

    @GetMapping("/deleteGoodsType/{id}")
    public String deleteGoodsType(@PathVariable Integer id) {
        goodsService.deleteType(id);
        return "redirect:/admin/selectGoodsType";
    }
}
