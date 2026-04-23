package com.regradar.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.regradar.dto.AiEnrichment;
import okhttp3.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
public class AiEnrichmentService {

    // application.yaml se Groq key aayegi
    @Value("${groq.api.key}")
    private String apiKey;

    private final OkHttpClient httpClient = new OkHttpClient.Builder()
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(60, TimeUnit.SECONDS)
            .build();

    private final ObjectMapper objectMapper = new ObjectMapper();

    public AiEnrichment enrich(String titleArabic, String bodyArabic) {

        if (titleArabic == null || titleArabic.isEmpty()) {
            return AiEnrichment.defaultValues();
        }

        try {
            String prompt = """
                You are an expert in Saudi Arabian business regulations.
                Analyze this Arabic regulation and respond ONLY in valid JSON.
                No extra text, no markdown, just pure JSON.
                
                Arabic Title: %s
                Arabic Content: %s
                
                Respond with exactly this JSON:
                {
                  "summaryEnglish": "2-3 sentence plain English summary",
                  "sector": "one of: FINTECH, RETAIL, HEALTHCARE, CONSTRUCTION, ENERGY, LOGISTICS, GENERAL",
                  "urgencyScore": <integer 1-10>,
                  "deadlineText": "deadline if mentioned, otherwise null"
                }
                """.formatted(
                    titleArabic,
                    bodyArabic != null ?
                            bodyArabic.substring(0, Math.min(bodyArabic.length(), 2000)) : ""
            );

            // Groq ka request format — OpenAI jaisa hi hai!
            String requestBody = objectMapper.writeValueAsString(
                    new java.util.HashMap<>() {{
                        put("model", "llama-3.1-8b-instant");
                        put("messages", new java.util.List[] {
                                java.util.List.of(
                                        new java.util.HashMap<>() {{
                                            put("role", "user");
                                            put("content", prompt);
                                        }}
                                )
                        }[0]);
                        put("temperature", 0.1);
                    }}
            );

            Request request = new Request.Builder()
                    .url("https://api.groq.com/openai/v1/chat/completions")
                    .header("Authorization", "Bearer " + apiKey)
                    .header("Content-Type", "application/json")
                    .post(RequestBody.create(
                            requestBody,
                            MediaType.get("application/json")
                    ))
                    .build();

            try (Response response = httpClient.newCall(request).execute()) {

                if (!response.isSuccessful()) {
                    System.err.println("Groq API error: " + response.code()
                            + " " + response.body().string());
                    return AiEnrichment.defaultValues();
                }

                String responseBody = response.body().string();
                JsonNode root = objectMapper.readTree(responseBody);

                // Groq response format OpenAI jaisa hai
                String content = root
                        .path("choices")
                        .get(0)
                        .path("message")
                        .path("content")
                        .asText();

                System.out.println("Groq raw response: " + content);

                // Clean karo agar markdown wrap ho
                content = content
                        .replace("```json", "")
                        .replace("```", "")
                        .trim();

                JsonNode aiJson = objectMapper.readTree(content);

                return AiEnrichment.builder()
                        .summaryEnglish(aiJson.path("summaryEnglish")
                                .asText("No summary available"))
                        .sector(aiJson.path("sector").asText("GENERAL"))
                        .urgencyScore(aiJson.path("urgencyScore").asInt(5))
                        .deadlineText(aiJson.path("deadlineText").asText(null))
                        .build();
            }

        } catch (Exception e) {
            System.err.println("AI enrichment failed: " + e.getMessage());
            return AiEnrichment.defaultValues();
        }
    }
}