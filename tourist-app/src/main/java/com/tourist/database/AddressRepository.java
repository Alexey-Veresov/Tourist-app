package com.tourist.database;

import com.tourist.database.models.Address;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AddressRepository {
    
    // Адрес с полным иерархическим названием
    public Address getAddressById(Long id) throws SQLException {
        String sql = 
            "SELECT " +
            "   a.addres_id, " +
            "   cv1.name as country, " +
            "   cv2.name as region, " +
            "   cv3.name as oblast, " +
            "   cv4.name as city, " +
            "   cv5.name as district, " +
            "   cv6.name as street, " +
            "   cv7.name as building " +
            "FROM address a " +
            "LEFT JOIN categorie_value cv1 ON a.level_1_value = cv1.categorie_value_id " +
            "LEFT JOIN categorie_value cv2 ON a.level_2_value = cv2.categorie_value_id " +
            "LEFT JOIN categorie_value cv3 ON a.level_3_value = cv3.categorie_value_id " +
            "LEFT JOIN categorie_value cv4 ON a.level_4_value = cv4.categorie_value_id " +
            "LEFT JOIN categorie_value cv5 ON a.level_5_value = cv5.categorie_value_id " +
            "LEFT JOIN categorie_value cv6 ON a.level_6_value = cv6.categorie_value_id " +
            "LEFT JOIN categorie_value cv7 ON a.level_7_value = cv7.categorie_value_id " +
            "WHERE a.addres_id = ?";
        
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setLong(1, id);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                Address address = new Address();
                address.setAddressId(rs.getLong("addres_id"));
                
                StringBuilder fullAddress = new StringBuilder();
                
                String country = rs.getString("country");
                if (country != null) fullAddress.append(country);
                
                String region = rs.getString("region");
                if (region != null) fullAddress.append(", ").append(region);
                
                String oblast = rs.getString("oblast");
                if (oblast != null) fullAddress.append(", ").append(oblast);
                
                String city = rs.getString("city");
                if (city != null) fullAddress.append(", ").append(city);
                
                String district = rs.getString("district");
                if (district != null) fullAddress.append(", ").append(district);
                
                String street = rs.getString("street");
                if (street != null) fullAddress.append(", ").append(street);
                
                String building = rs.getString("building");
                if (building != null) fullAddress.append(", ").append(building);
                
                address.setFullAddress(fullAddress.toString());
                address.setCountry(country);
                address.setRegion(region);
                address.setCity(city);
                address.setStreet(street);
                address.setBuilding(building);
                
                return address;
            }
        }
        return null;
    }
    
    public List<Address> getAllAddresses() throws SQLException {
        List<Address> addresses = new ArrayList<>();
        String sql = 
            "SELECT " +
            "   a.addres_id, " +
            "   cv1.name as country, " +
            "   cv2.name as region, " +
            "   cv3.name as oblast, " +
            "   cv4.name as city, " +
            "   cv5.name as district, " +
            "   cv6.name as street, " +
            "   cv7.name as building " +
            "FROM address a " +
            "LEFT JOIN categorie_value cv1 ON a.level_1_value = cv1.categorie_value_id " +
            "LEFT JOIN categorie_value cv2 ON a.level_2_value = cv2.categorie_value_id " +
            "LEFT JOIN categorie_value cv3 ON a.level_3_value = cv3.categorie_value_id " +
            "LEFT JOIN categorie_value cv4 ON a.level_4_value = cv4.categorie_value_id " +
            "LEFT JOIN categorie_value cv5 ON a.level_5_value = cv5.categorie_value_id " +
            "LEFT JOIN categorie_value cv6 ON a.level_6_value = cv6.categorie_value_id " +
            "LEFT JOIN categorie_value cv7 ON a.level_7_value = cv7.categorie_value_id " +
            "ORDER BY a.addres_id";
        
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Address address = new Address();
                address.setAddressId(rs.getLong("addres_id"));
                
                StringBuilder fullAddress = new StringBuilder();
                
                String country = rs.getString("country");
                if (country != null) fullAddress.append(country);
                
                String region = rs.getString("region");
                if (region != null) fullAddress.append(", ").append(region);
                
                String oblast = rs.getString("oblast");
                if (oblast != null) fullAddress.append(", ").append(oblast);
                
                String city = rs.getString("city");
                if (city != null) fullAddress.append(", ").append(city);
                
                String district = rs.getString("district");
                if (district != null) fullAddress.append(", ").append(district);
                
                String street = rs.getString("street");
                if (street != null) fullAddress.append(", ").append(street);
                
                String building = rs.getString("building");
                if (building != null) fullAddress.append(", ").append(building);
                
                address.setFullAddress(fullAddress.toString());
                address.setCountry(country);
                address.setRegion(region);
                address.setCity(city);
                address.setStreet(street);
                address.setBuilding(building);
                
                addresses.add(address);
            }
        }
        return addresses;
    }
}