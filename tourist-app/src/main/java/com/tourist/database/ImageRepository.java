package com.tourist.database;

import com.tourist.database.models.Image;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ImageRepository {
    
    public List<Image> getImagesByLandmarkId(int landmarkId) throws SQLException {
        List<Image> images = new ArrayList<>();
        String sql = "SELECT image_id, file_name, file_size, width, height, created_at, created_by " +
                     "FROM landmark_images WHERE landmark_id = ? ORDER BY image_id";
        
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, landmarkId);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Image image = new Image();
                image.setImageId(rs.getInt("image_id"));
                image.setFileName(rs.getString("file_name"));
                image.setFileSize(rs.getInt("file_size"));
                image.setWidth(rs.getInt("width"));
                image.setHeight(rs.getInt("height"));
                image.setCreatedAt(rs.getTimestamp("created_at"));
                image.setCreatedBy(rs.getInt("created_by"));
                images.add(image);
            }
        }
        return images;
    }
}