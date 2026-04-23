package com.regradar.dto;

import lombok.Builder;
import lombok.Data;

// AI se jo data milega usse yahan store karenge
@Data
@Builder
public class AiEnrichment {

    private String summaryEnglish;
    private String sector;
    private Integer urgencyScore;
    private String deadlineText;

    // Jab AI fail ho jaye toh yeh default values use hongi
    public static AiEnrichment defaultValues() {
        return AiEnrichment.builder()
                .summaryEnglish("Summary not available")
                .sector("GENERAL")
                .urgencyScore(5)
                .deadlineText(null)
                .build();
    }
}
