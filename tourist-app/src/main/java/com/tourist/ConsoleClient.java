package com.tourist;

import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.URI;
import java.util.Scanner;

public class ConsoleClient {
    private static final String BASE_URL = "http://localhost:8080";
    private static final HttpClient client = HttpClient.newHttpClient();
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) throws Exception {
        System.out.println("========================================");
        System.out.println("  ТУРИСТИЧЕСКИЙ ГИД - КОНСОЛЬНЫЙ КЛИЕНТ");
        System.out.println("========================================");
        System.out.println("  Сервер: " + BASE_URL);
        System.out.println("========================================\n");
        
        while (true) {
            printMenu();
            System.out.print("\nВыберите действие (1-12): ");
            String choice = scanner.nextLine();
            
            try {
                switch (choice) {
                    case "1":
                        getAllLandmarks();
                        break;
                    case "2":
                        getLandmarkById();
                        break;
                    case "3":
                        searchLandmarks();
                        break;
                    case "4":
                        createLandmark();
                        break;
                    case "5":
                        updateLandmark();
                        break;
                    case "6":
                        deleteLandmark();
                        break;
                    case "7":
                        getAllCategories();
                        break;
                    case "8":
                        getCategoryById();
                        break;
                    case "9":
                        getAllAddresses();
                        break;
                    case "10":
                        getAddressById();
                        break;
                    case "11":
                        healthCheck();
                        break;
                    case "12":
                        System.out.println("\nДо свидания!");
                        return;
                    default:
                        System.out.println("Неверный выбор!");
                }
            } catch (Exception e) {
                System.err.println("Ошибка: " + e.getMessage());
                System.err.println("Убедитесь, что сервер запущен на порту 8080");
            }
        }
    }
    
    private static void printMenu() {
        System.out.println("\n========================================");
        System.out.println("              ГЛАВНОЕ МЕНЮ");
        System.out.println("========================================");
        System.out.println("1. Все достопримечательности");
        System.out.println("2. Найти достопримечательность по ID");
        System.out.println("3. Поиск по названию");
        System.out.println("4. Создать достопримечательность (POST)");
        System.out.println("5. Обновить достопримечательность (PUT)");
        System.out.println("6. Удалить достопримечательность (DELETE)");
        System.out.println("7. Все категории");
        System.out.println("8. Найти категорию по ID");
        System.out.println("9. Все адреса");
        System.out.println("10. Найти адрес по ID");
        System.out.println("11. Проверка здоровья сервера");
        System.out.println("12. Выход");
        System.out.println("========================================");
    }
    
    // достопримечательности
    
    private static void getAllLandmarks() throws Exception {
        System.out.println("\nGET /api/landmarks");
        String response = sendGetRequest("/api/landmarks");
        System.out.println("Ответ:\n" + formatJson(response));
    }
    
    private static void getLandmarkById() throws Exception {
        System.out.print("Введите ID достопримечательности: ");
        String id = scanner.nextLine();
        System.out.println("\nGET /api/landmarks/" + id);
        String response = sendGetRequest("/api/landmarks/" + id);
        System.out.println("Ответ:\n" + formatJson(response));
    }
    
    private static void searchLandmarks() throws Exception {
        System.out.print("Введите поисковый запрос: ");
        String query = scanner.nextLine();
         String encodedQuery;
        try {
            // Конвертируем из Windows-1251 в UTF-8
            byte[] bytes = query.getBytes("Windows-1251");
            String utf8String = new String(bytes, "UTF-8");
            encodedQuery = java.net.URLEncoder.encode(utf8String, "UTF-8");
        } catch (Exception e) {
            // Если не получилось, используем стандартную кодировку
            encodedQuery = java.net.URLEncoder.encode(query, "UTF-8");
        }
        
        System.out.println("\n📡 GET /api/search?q=" + query);
        System.out.println("Закодированный запрос: " + encodedQuery);
        
        String response = sendGetRequest("/api/search?q=" + encodedQuery);
        System.out.println("Ответ:\n" + formatJson(response));
    }
    
    private static void createLandmark() throws Exception {
        System.out.println("\nСОЗДАНИЕ НОВОЙ ДОСТОПРИМЕЧАТЕЛЬНОСТИ");
        System.out.print("Введите название: ");
        String name = scanner.nextLine();
        System.out.print("Введите описание: ");
        String description = scanner.nextLine();
        
        String utf8Name = new String(name.getBytes("Windows-1251"), "UTF-8");
        String utf8Description = new String(description.getBytes("Windows-1251"), "UTF-8");
        
        String jsonBody = String.format("{\"name\":\"%s\",\"description\":\"%s\"}", utf8Name, utf8Description);
        
        System.out.println("\n📡 POST /api/landmarks");
        System.out.println("Тело запроса: " + jsonBody);
        
        String response = sendPostRequest("/api/landmarks", jsonBody);
        System.out.println("Ответ:\n" + formatJson(response));
    }
    
    private static void updateLandmark() throws Exception {
        System.out.println("\nОБНОВЛЕНИЕ ДОСТОПРИМЕЧАТЕЛЬНОСТИ");
        System.out.print("Введите ID для обновления: ");
        String id = scanner.nextLine();
        System.out.print("Введите новое название: ");
        String name = scanner.nextLine();
        System.out.print("Введите новое описание: ");
        String description = scanner.nextLine();
        
        String jsonBody = String.format("{\"name\":\"%s\",\"description\":\"%s\"}", name, description);
        System.out.println("\nPUT /api/landmarks/" + id);
        System.out.println("Тело запроса: " + jsonBody);
        
        String response = sendPutRequest("/api/landmarks/" + id, jsonBody);
        System.out.println("Ответ:\n" + formatJson(response));
    }
    
    private static void deleteLandmark() throws Exception {
        System.out.println("\nУДАЛЕНИЕ ДОСТОПРИМЕЧАТЕЛЬНОСТИ");
        System.out.print("Введите ID для удаления: ");
        String id = scanner.nextLine();
        System.out.println("\nDELETE /api/landmarks/" + id);
        
        String response = sendDeleteRequest("/api/landmarks/" + id);
        System.out.println("Ответ:\n" + formatJson(response));
    }
    
    // Категории
    
    private static void getAllCategories() throws Exception {
        System.out.println("\nGET /api/categories");
        String response = sendGetRequest("/api/categories");
        System.out.println("Ответ:\n" + formatJson(response));
    }
    
    private static void getCategoryById() throws Exception {
        System.out.print("Введите ID категории: ");
        String id = scanner.nextLine();
        System.out.println("\nGET /api/categories/" + id);
        String response = sendGetRequest("/api/categories/" + id);
        System.out.println("Ответ:\n" + formatJson(response));
    }
    
    // Адреса
    
    private static void getAllAddresses() throws Exception {
        System.out.println("\nGET /api/addresses");
        String response = sendGetRequest("/api/addresses");
        System.out.println("Ответ:\n" + formatJson(response));
    }
    
    private static void getAddressById() throws Exception {
        System.out.print("Введите ID адреса: ");
        String id = scanner.nextLine();
        System.out.println("\nGET /api/addresses/" + id);
        String response = sendGetRequest("/api/addresses/" + id);
        System.out.println("Ответ:\n" + formatJson(response));
    }
    
    //  Проверка здоровья
    
    private static void healthCheck() throws Exception {
        System.out.println("\nGET /api/health");
        String response = sendGetRequest("/api/health");
        System.out.println("Ответ:\n" + formatJson(response));
    }
    
    // HTTP методы 
    
    private static String sendGetRequest(String endpoint) throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create(BASE_URL + endpoint))
            .GET()
            .build();
        
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        System.out.println("Статус: " + response.statusCode());
        return response.body();
    }
    
    private static String sendPostRequest(String endpoint, String jsonBody) throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create(BASE_URL + endpoint))
            .header("Content-Type", "application/json")
            .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
            .build();
        
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        System.out.println("Статус: " + response.statusCode());
        return response.body();
    }
    
    private static String sendPutRequest(String endpoint, String jsonBody) throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create(BASE_URL + endpoint))
            .header("Content-Type", "application/json")
            .PUT(HttpRequest.BodyPublishers.ofString(jsonBody))
            .build();
        
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        System.out.println("Статус: " + response.statusCode());
        return response.body();
    }
    
    private static String sendDeleteRequest(String endpoint) throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create(BASE_URL + endpoint))
            .DELETE()
            .build();
        
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        System.out.println("Статус: " + response.statusCode());
        return response.body();
    }
    
    private static String formatJson(String json) {
        if (json == null || json.isEmpty()) {
            return json;
        }
        try {
            return json.replace(",", ",\n  ").replace("{", "{\n  ").replace("}", "\n}");
        } catch (Exception e) {
            return json;
        }
    }
}