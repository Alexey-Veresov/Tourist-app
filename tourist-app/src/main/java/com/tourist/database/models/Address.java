package com.tourist.database.models;

public class Address {
    private Long addressId;
    private String fullAddress;
    private String country;
    private String region;
    private String city;
    private String street;
    private String building;
    
    public Address() {}
    
    // Геттеры
    public Long getAddressId() { return addressId; }
    public String getFullAddress() { return fullAddress; }
    public String getCountry() { return country; }
    public String getRegion() { return region; }
    public String getCity() { return city; }
    public String getStreet() { return street; }
    public String getBuilding() { return building; }
    
    // Сеттеры
    public void setAddressId(Long addressId) { this.addressId = addressId; }
    public void setFullAddress(String fullAddress) { this.fullAddress = fullAddress; }
    public void setCountry(String country) { this.country = country; }
    public void setRegion(String region) { this.region = region; }
    public void setCity(String city) { this.city = city; }
    public void setStreet(String street) { this.street = street; }
    public void setBuilding(String building) { this.building = building; }
}