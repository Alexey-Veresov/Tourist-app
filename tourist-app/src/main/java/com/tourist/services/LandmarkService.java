package com.tourist.services;

import com.tourist.database.models.Landmark;
import com.tourist.database.LandmarkRepository;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

public class LandmarkService {
    private static final Logger logger = Logger.getLogger(LandmarkService.class.getName());
    private LandmarkRepository repository;
    private Gson gson;
    
    public LandmarkService() {
        repository = new LandmarkRepository();
        gson = new GsonBuilder().setPrettyPrinting().create();
    }
    
    public List<Landmark> getAllLandmarks() {
        try {
            return repository.getAllLandmarks();
        } catch (SQLException e) {
            logger.severe("Error getting landmarks: " + e.getMessage());
            return new ArrayList<>();
        }
    }
    
    public Landmark getLandmarkById(int id) {
        try {
            return repository.getLandmarkById(id);
        } catch (SQLException e) {
            logger.severe("Error getting landmark by id: " + e.getMessage());
            return null;
        }
    }
    
    public List<Landmark> searchLandmarks(String query) {
        try {
            return repository.searchLandmarks(query);
        } catch (SQLException e) {
            logger.severe("Error searching landmarks: " + e.getMessage());
            return new ArrayList<>();
        }
    }
    
    public String toJson(Object obj) {
        return gson.toJson(obj);
    }
}