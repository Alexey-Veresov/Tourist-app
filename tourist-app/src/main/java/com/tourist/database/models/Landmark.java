package com.tourist.database.models;

public class Landmark {
    private int id;
    private String name;
    private String description;
    private Integer addressId;
    
    public Landmark() {}
    
    public int getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public Integer getAddressId() { return addressId; }
    
    public void setId(int id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setDescription(String description) { this.description = description; }
    public void setAddressId(Integer addressId) { this.addressId = addressId; }
}