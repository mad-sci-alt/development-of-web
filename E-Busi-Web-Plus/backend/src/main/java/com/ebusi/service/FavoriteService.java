package com.ebusi.service;

import com.ebusi.entity.Favorite;
import com.ebusi.mapper.FavoriteMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FavoriteService {
    
    @Autowired
    private FavoriteMapper favoriteMapper;
    
    public List<Favorite> findByUserId(Long userId) {
        return favoriteMapper.findByUserId(userId);
    }
    
    public void addFavorite(Favorite favorite) {
        Favorite existing = favoriteMapper.findByUserIdAndProductId(favorite.getUserId(), favorite.getProductId());
        if (existing == null) {
            favoriteMapper.insert(favorite);
        }
    }
    
    public void removeFavorite(Long userId, Long productId) {
        favoriteMapper.deleteByUserIdAndProductId(userId, productId);
    }
}

