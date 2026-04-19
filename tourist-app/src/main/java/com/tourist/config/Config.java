package com.tourist.config;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
import java.util.logging.Logger;

public class Config {
    private static final Logger logger = Logger.getLogger(Config.class.getName());
    private static Config instance;
    
    private Properties properties = new Properties();
    
    private Config() {
        loadConfig();
    }
    
    private void loadConfig() {
        try {
            FileInputStream fis = new FileInputStream(".env");
            properties.load(fis);
            fis.close();
            logger.info("Configuration loaded from .env file");
        } catch (IOException e) {
            logger.warning("No .env file found, using default values");

            properties.setProperty("SERVER_PORT", "8080");
            properties.setProperty("DB_URL", "jdbc:postgresql://localhost:5432/postgres");
            properties.setProperty("DB_USER", "postgres");
            properties.setProperty("DB_PASSWORD", "postgres");
        }
    }
    
    public static Config getInstance() {
        if (instance == null) {
            instance = new Config();
        }
        return instance;
    }
    
    public int getServerPort() {
        return Integer.parseInt(properties.getProperty("SERVER_PORT", "8080"));
    }
    
    public String getDbUrl() {
        return properties.getProperty("DB_URL", "jdbc:postgresql://localhost:5432/postgres");
    }
    
    public String getDbUser() {
        return properties.getProperty("DB_USER", "postgres");
    }
    
    public String getDbPassword() {
        return properties.getProperty("DB_PASSWORD", "postgres");
    }
}