package com.aababou.FoodApp.category.repositories;

import com.aababou.FoodApp.category.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

/*
author otman
    */
    public interface CategoryRepository extends JpaRepository<Category, Long> {

}
