package com.starbucks.barista_api.service;

import com.starbucks.barista_api.model.Promotion;
import com.starbucks.barista_api.repository.PromotionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class PromotionService {

    @Autowired
    private PromotionRepository promotionRepository;

    public List<Promotion> getAllPromotions() {
        return promotionRepository.findAll();
    }

    public List<Promotion> getActivePromotions() {
        return promotionRepository.findActiveNow(LocalDateTime.now());
    }

    public Optional<Promotion> getPromotionById(Long id) {
        return promotionRepository.findById(id);
    }

    public Promotion createPromotion(Promotion promotion) {
        return promotionRepository.save(promotion);
    }

    public Promotion updatePromotion(Long id, Promotion updated) {
        return promotionRepository.findById(id).map(promotion -> {
            promotion.setName(updated.getName());
            promotion.setDescription(updated.getDescription());
            promotion.setDiscountType(updated.getDiscountType());
            promotion.setDiscountValue(updated.getDiscountValue());
            promotion.setStartDate(updated.getStartDate());
            promotion.setEndDate(updated.getEndDate());
            promotion.setActive(updated.getActive());
            return promotionRepository.save(promotion);
        }).orElseThrow(() -> new RuntimeException("Promoción no encontrada"));
    }

    public void deletePromotion(Long id) {
        promotionRepository.deleteById(id);
    }
}