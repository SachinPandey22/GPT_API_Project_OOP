package apiOperations;

import utilities.EnvReader;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class DrawCompletions extends AbstractOpenAIRequest {
    private final String prompt;
    private final String model;

    public DrawCompletions(String prompt, String model) {
        this.prompt = prompt;
        this.model = model;
    }

    public String generateImage() {
        String apiKey = EnvReader.getApiKey();
        String requestBody = String.format(
                "{ \"prompt\": \"%s\", \"model\": \"%s\", \"size\": \"1024x1024\", \"user\": \"%s\" }",
                prompt,
                model,
                System.getenv("USER") // or hardcode your NETID if needed
        );

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://api.openai.com/v1/images/generations"))
                .header("Content-Type", "application/json")
                .header("Authorization", "Bearer " + apiKey)
                .POST(HttpRequest.BodyPublishers.ofString(requestBody))
                .build();

        HttpClient client = HttpClient.newHttpClient();
        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            String responseBody = response.body();

            // Extract image URL manually from response
            int urlIndex = responseBody.indexOf("\"url\":\"");
            if (urlIndex != -1) {
                int urlStart = urlIndex + 7;
                int urlEnd = responseBody.indexOf("\"", urlStart);
                return responseBody.substring(urlStart, urlEnd).replace("\\/", "/");
            } else {
                System.out.println("Image URL not found in response.");
                return null;
            }

        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
            return null;
        }
    }
}
