package com.atzsh.ebusiweb.controller;

import com.atzsh.ebusiweb.entity.Goods;
import com.atzsh.ebusiweb.entity.GoodsType;
import com.atzsh.ebusiweb.service.GoodsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
public class AdminGoodsController {

    @Autowired
    private GoodsService goodsService;

    // Goods Management
    @GetMapping("/goods")
    public ResponseEntity<List<Goods>> getGoods(@RequestParam(required = false) String goodsname) {
        List<Goods> goodsList = goodsService.findGoods(goodsname);
        return ResponseEntity.ok(goodsList);
    }

    @GetMapping("/goods/{id}")
    public ResponseEntity<Goods> getGoodsById(@PathVariable Integer id) {
        Goods goods = goodsService.findById(id);
        return goods != null ? ResponseEntity.ok(goods) : ResponseEntity.notFound().build();
    }

    @PostMapping("/goods")
    public ResponseEntity<Map<String, Object>> saveGoods(@RequestBody Goods goods) {
        Map<String, Object> response = new HashMap<>();
        try {
            goodsService.saveGoods(goods);
            response.put("success", true);
            response.put("message", "Goods saved successfully");
            response.put("goods", goods);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Failed to save goods: " + e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }

    @DeleteMapping("/goods/{id}")
    public ResponseEntity<Map<String, Object>> deleteGoods(@PathVariable Integer id) {
        Map<String, Object> response = new HashMap<>();
        try {
            goodsService.deleteGoods(id);
            response.put("success", true);
            response.put("message", "Goods deleted successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Failed to delete goods: " + e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }

    // Goods Type Management
    @GetMapping("/goodsTypes")
    public ResponseEntity<List<GoodsType>> getGoodsTypes() {
        List<GoodsType> typeList = goodsService.findAllTypes();
        return ResponseEntity.ok(typeList);
    }

    @GetMapping("/goodsTypes/{id}")
    public ResponseEntity<GoodsType> getGoodsTypeById(@PathVariable Integer id) {
        GoodsType goodsType = goodsService.findTypeById(id);
        return goodsType != null ? ResponseEntity.ok(goodsType) : ResponseEntity.notFound().build();
    }

    @PostMapping("/goodsTypes")
    public ResponseEntity<Map<String, Object>> saveGoodsType(@RequestBody GoodsType goodsType) {
        Map<String, Object> response = new HashMap<>();
        try {
            goodsService.saveType(goodsType);
            response.put("success", true);
            response.put("message", "Goods type saved successfully");
            response.put("goodsType", goodsType);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Failed to save goods type: " + e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }

    @DeleteMapping("/goodsTypes/{id}")
    public ResponseEntity<Map<String, Object>> deleteGoodsType(@PathVariable Integer id) {
        Map<String, Object> response = new HashMap<>();
        try {
            goodsService.deleteType(id);
            response.put("success", true);
            response.put("message", "Goods type deleted successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Failed to delete goods type: " + e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
}
