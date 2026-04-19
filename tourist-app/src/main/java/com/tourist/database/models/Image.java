package com.tourist.database.models;

import java.sql.Timestamp;

public class Image {
    private int imageId;
    private String fileName;
    private int fileSize;
    private int width;
    private int height;
    private Timestamp createdAt;
    private Integer createdBy;
    
    public Image() {}
    
    public int getImageId() { return imageId; }
    public String getFileName() { return fileName; }
    public int getFileSize() { return fileSize; }
    public int getWidth() { return width; }
    public int getHeight() { return height; }
    public Timestamp getCreatedAt() { return createdAt; }
    public Integer getCreatedBy() { return createdBy; }
    
    public void setImageId(int imageId) { this.imageId = imageId; }
    public void setFileName(String fileName) { this.fileName = fileName; }
    public void setFileSize(int fileSize) { this.fileSize = fileSize; }
    public void setWidth(int width) { this.width = width; }
    public void setHeight(int height) { this.height = height; }
    public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }
    public void setCreatedBy(Integer createdBy) { this.createdBy = createdBy; }
}