package com.starbucks.barista_api.repository;

import com.starbucks.barista_api.model.Ingredient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface IngredientRepository extends JpaRepository<Ingredient, Long> {

    @Query("SELECT i FROM Ingredient i WHERE i.stock <= i.minStock")
    List<Ingredient> findLowStock();
}