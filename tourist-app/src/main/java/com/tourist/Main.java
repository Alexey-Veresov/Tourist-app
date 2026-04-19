package com.tourist;

import com.tourist.services.LandmarkService;
import com.tourist.services.AddressService;
import com.tourist.services.CategoryService;
import com.tourist.database.models.Landmark;
import com.tourist.database.models.Address;
import com.tourist.database.models.Category;
import com.tourist.database.DatabaseConnection;
import static spark.Spark.*;


public class Main {
    private static LandmarkService landmarkService = new LandmarkService();
    private static AddressService addressService = new AddressService();
    private static CategoryService categoryService = new CategoryService();
    
    public static void main(String[] args) {
        DatabaseConnection.getInstance().testConnection();
        
        port(8080);
        
        // CORS
        before((request, response) -> {
            response.header("Access-Control-Allow-Origin", "*");
            response.header("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");
            response.header("Access-Control-Allow-Headers", "Content-Type");
        });
        
        options("/*", (request, response) -> "OK");
        
        // показатть все достопримечательности
        get("/api/landmarks", (req, res) -> {
            res.type("application/json");
            return landmarkService.toJson(landmarkService.getAllLandmarks());
        });
        
        // найти по ID
        get("/api/landmarks/:id", (req, res) -> {
            res.type("application/json");
            int id = Integer.parseInt(req.params(":id"));
            Landmark landmark = landmarkService.getLandmarkById(id);
            if (landmark != null) {
                return landmarkService.toJson(landmark);
            }
            res.status(404);
            return "{\"error\": \"Не найдено\"}";
        });
        
        // создать новую достопримечательность
        post("/api/landmarks", (req, res) -> {
            res.type("application/json");
            String body = req.body();
            return "{\"message\": \"POST request received\", \"data\": " + body + "}";
        });
        
        // обновить достопримечательность
        put("/api/landmarks/:id", (req, res) -> {
            res.type("application/json");
            int id = Integer.parseInt(req.params(":id"));
            String body = req.body();
            return "{\"message\": \"PUT request for id " + id + "\", \"data\": " + body + "}";
        });
        
        // удалить достопримечательность
        delete("/api/landmarks/:id", (req, res) -> {
            res.type("application/json");
            int id = Integer.parseInt(req.params(":id"));
            return "{\"message\": \"DELETE request for id " + id + "\"}";
        });
        
        // Поиск
        get("/api/search", (req, res) -> {
            res.type("application/json");
            String query = req.queryParams("q");
            if (query == null || query.isEmpty()) {
                res.status(400);
                return "{\"error\": \"По этому параметру ничего не найдено\"}";
            }
            return landmarkService.toJson(landmarkService.searchLandmarks(query));
        });
        
        // Адреса
        get("/api/addresses", (req, res) -> {
            res.type("application/json");
            return addressService.toJson(addressService.getAllAddresses());
        });
        
        get("/api/addresses/:id", (req, res) -> {
            res.type("application/json");
            Long id = Long.parseLong(req.params(":id"));
            Address address = addressService.getAddressById(id);
            if (address != null) {
                return addressService.toJson(address);
            }
            res.status(404);
            return "{\"error\": \"Адрес не найден\"}";
        });
        
        // Категории
        get("/api/categories", (req, res) -> {
            res.type("application/json");
            return categoryService.toJson(categoryService.getAllCategories());
        });
        
        get("/api/categories/:id", (req, res) -> {
            res.type("application/json");
            int id = Integer.parseInt(req.params(":id"));
            Category category = categoryService.getCategoryById(id);
            if (category != null) {
                return categoryService.toJson(category);
            }
            res.status(404);
            return "{\"error\": \"Категория не найдена\"}";
        });
        
        // Проверка здоровья сервера
        get("/api/health", (req, res) -> {
            res.type("application/json");
            return "{\"status\": \"OK\", \"timestamp\": " + System.currentTimeMillis() + "}";
        });
        
        System.out.println("========================================");
        System.out.println("  🌍 Туристический гид ");
        System.out.println("========================================");
        System.out.println("  GET  /api/landmarks");
        System.out.println("  GET  /api/landmarks/:id");
        System.out.println("  POST /api/landmarks");
        System.out.println("  PUT  /api/landmarks/:id");
        System.out.println("  DELETE /api/landmarks/:id");
        System.out.println("  GET  /api/search?q=...");
        System.out.println("  GET  /api/addresses");
        System.out.println("  GET  /api/addresses/:id");
        System.out.println("  GET  /api/categories");
        System.out.println("  GET  /api/categories/:id");
        System.out.println("  GET  /api/health");
        System.out.println("========================================");
        System.out.println("  Сервер запущен, порт 8080");
        System.out.println("========================================");
    }
}