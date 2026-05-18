package com.example.nomow_internship_back.Service;


import com.example.nomow_internship_back.Entity.Company;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import java.util.List;
import java.util.Map;

@Service
public class AiService {

    @Value("${groq.api.key}")
    private String apiKey;

    private final RestTemplate restTemplate = new RestTemplate();

    public String ask(Company company, String question) {
        String prompt = "Company: " + company.getName() +
                " | Sector: " + company.getSector() +
                " | Country: " + company.getCountry() +
                " | Founded: " + company.getFoundedYear() +
                " | Employees: " + company.getEmployeeCount() +
                "\nDescription: " + company.getDescription() +
                "\nQuestion: " + question +
                "\nAnswer briefly in 2-3 sentences.";

        Map<String, Object> body = Map.of(
                "model", "llama-3.3-70b-versatile",
                "messages", List.of(Map.of("role", "user", "content", prompt))
        );

        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "Bearer " + apiKey);
        headers.setContentType(MediaType.APPLICATION_JSON);

        var response = restTemplate.postForObject(
                "https://api.groq.com/openai/v1/chat/completions",
                new HttpEntity<>(body, headers),
                Map.class
        );

        return ((Map<String, String>) ((Map) ((List) response.get("choices")).get(0)).get("message")).get("content");
    }
}
