package com.tourist.database;

import com.tourist.database.models.Landmark;
import com.tourist.database.models.Category;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LandmarkRepository {
    
    public List<Landmark> getAllLandmarks() throws SQLException {
        List<Landmark> landmarks = new ArrayList<>();
        String sql = "SELECT landmark_id, name, description, address_id FROM landmark ORDER BY landmark_id";
        
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Landmark landmark = new Landmark();
                landmark.setId(rs.getInt("landmark_id"));
                landmark.setName(rs.getString("name"));
                landmark.setDescription(rs.getString("description"));
                landmark.setAddressId(rs.getInt("address_id"));
                landmarks.add(landmark);
            }
        }
        return landmarks;
    }
    
    public Landmark getLandmarkById(int id) throws SQLException {
        String sql = "SELECT landmark_id, name, description, address_id FROM landmark WHERE landmark_id = ?";
        
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                Landmark landmark = new Landmark();
                landmark.setId(rs.getInt("landmark_id"));
                landmark.setName(rs.getString("name"));
                landmark.setDescription(rs.getString("description"));
                landmark.setAddressId(rs.getInt("address_id"));
                return landmark;
            }
        }
        return null;
    }
    
    public List<Landmark> searchLandmarks(String searchTerm) throws SQLException {
        List<Landmark> landmarks = new ArrayList<>();
        String sql = "SELECT landmark_id, name, description, address_id FROM landmark WHERE LOWER(name) LIKE LOWER(?) OR LOWER(description) LIKE LOWER(?)";
        
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            String likePattern = "%" + searchTerm + "%";
            pstmt.setString(1, likePattern);
            pstmt.setString(2, likePattern);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Landmark landmark = new Landmark();
                landmark.setId(rs.getInt("landmark_id"));
                landmark.setName(rs.getString("name"));
                landmark.setDescription(rs.getString("description"));
                landmark.setAddressId(rs.getInt("address_id"));
                landmarks.add(landmark);
            }
        }
        return landmarks;
    }
    
    public int addLandmark(Landmark landmark) throws SQLException {
        String sql = "INSERT INTO landmark (name, description, address_id) VALUES (?, ?, ?) RETURNING landmark_id";
        
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, landmark.getName());
            pstmt.setString(2, landmark.getDescription());
            pstmt.setObject(3, landmark.getAddressId());
            
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
            return -1;
        }
    }
    
    public boolean updateLandmark(Landmark landmark) throws SQLException {
        String sql = "UPDATE landmark SET name = ?, description = ?, address_id = ? WHERE landmark_id = ?";
        
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, landmark.getName());
            pstmt.setString(2, landmark.getDescription());
            pstmt.setObject(3, landmark.getAddressId());
            pstmt.setInt(4, landmark.getId());
            
            return pstmt.executeUpdate() > 0;
        }
    }
    
    public boolean deleteLandmark(int id) throws SQLException {
        String sql = "DELETE FROM landmark WHERE landmark_id = ?";
        
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
        }
    }
    
    public List<Category> getCategoriesForLandmark(int landmarkId) throws SQLException {
        List<Category> categories = new ArrayList<>();
        String sql = "SELECT c.category_landmark_id, c.name " +
                     "FROM landmark_categories lc " +
                     "JOIN categories_landmark c ON lc.categories_id = c.category_landmark_id " +
                     "WHERE lc.landmark_id = ?";
        
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, landmarkId);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Category category = new Category();
                category.setCategoryId(rs.getInt("category_landmark_id"));
                category.setName(rs.getString("name"));
                categories.add(category);
            }
        }
        return categories;
    }
}