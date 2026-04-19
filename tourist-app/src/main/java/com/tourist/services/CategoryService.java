package com.tourist.services;

import com.tourist.database.CategoryRepository;
import com.tourist.database.models.Category;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

public class CategoryService {
    private static final Logger logger = Logger.getLogger(CategoryService.class.getName());
    private CategoryRepository repository;
    private Gson gson;
    
    public CategoryService() {
        repository = new CategoryRepository();
        gson = new GsonBuilder().setPrettyPrinting().create();
    }
    
    public List<Category> getAllCategories() {
        try {
            return repository.getAllCategories();
        } catch (SQLException e) {
            logger.severe("Error getting categories: " + e.getMessage());
            return new ArrayList<>();
        }
    }
    
    public Category getCategoryById(int id) {
        try {
            return repository.getCategoryById(id);
        } catch (SQLException e) {
            logger.severe("Error getting category: " + e.getMessage());
            return null;
        }
    }
    
    public String toJson(Object obj) {
        return gson.toJson(obj);
    }
}