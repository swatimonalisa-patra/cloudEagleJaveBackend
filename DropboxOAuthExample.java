package com.example.dropbox;

import io.github.cdimascio.dotenv.Dotenv;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class DropboxClient {

    public static void main(String[] args) {
        // Load .env file
        Dotenv dotenv = Dotenv.load();
        String accessToken = dotenv.get("DROPBOX_ACCESS_TOKEN");

        if (accessToken == null || accessToken.isEmpty()) {
            System.out.println("❌ Missing DROPBOX_ACCESS_TOKEN in .env file");
            return;
        }

        try {
            // Dropbox API endpoint
            String url = "https://api.dropboxapi.com/2/users/get_current_account";

            // Prepare request
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .header("Authorization", "Bearer " + accessToken)
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString("{}"))
                    .build();

            // Send request
            HttpClient client = HttpClient.newHttpClient();
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            // Print response
            System.out.println("✅ Response Code: " + response.statusCode());
            System.out.println("Response Body:\n" + response.body());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
