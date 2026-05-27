package com.starbucks.barista_api.service;

import com.starbucks.barista_api.model.Ingredient;
import com.starbucks.barista_api.repository.IngredientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class IngredientService {

    @Autowired
    private IngredientRepository ingredientRepository;

    public List<Ingredient> getAllIngredients() {
        return ingredientRepository.findAll();
    }

    public List<Ingredient> getLowStock() {
        return ingredientRepository.findLowStock();
    }

    public Optional<Ingredient> getIngredientById(Long id) {
        return ingredientRepository.findById(id);
    }

    public Ingredient createIngredient(Ingredient ingredient) {
        return ingredientRepository.save(ingredient);
    }

    public Ingredient updateIngredient(Long id, Ingredient updated) {
        return ingredientRepository.findById(id).map(ingredient -> {
            ingredient.setName(updated.getName());
            ingredient.setStock(updated.getStock());
            ingredient.setUnit(updated.getUnit());
            ingredient.setMinStock(updated.getMinStock());
            ingredient.setCategory(updated.getCategory());
            return ingredientRepository.save(ingredient);
        }).orElseThrow(() -> new RuntimeException("Ingrediente no encontrado"));
    }

    public void deleteIngredient(Long id) {
        ingredientRepository.deleteById(id);
    }
}