package com.tourist.services;

import com.tourist.database.AddressRepository;
import com.tourist.database.models.Address;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

public class AddressService {
    private static final Logger logger = Logger.getLogger(AddressService.class.getName());
    private AddressRepository repository;
    private Gson gson;
    
    public AddressService() {
        repository = new AddressRepository();
        gson = new GsonBuilder().setPrettyPrinting().create();
    }
    
    public Address getAddressById(Long id) {
        try {
            return repository.getAddressById(id);
        } catch (SQLException e) {
            logger.severe("Error getting address: " + e.getMessage());
            return null;
        }
    }
    
    public List<Address> getAllAddresses() {
        try {
            return repository.getAllAddresses();
        } catch (SQLException e) {
            logger.severe("Error getting addresses: " + e.getMessage());
            return new ArrayList<>();
        }
    }
    
    public String toJson(Object obj) {
        return gson.toJson(obj);
    }
}