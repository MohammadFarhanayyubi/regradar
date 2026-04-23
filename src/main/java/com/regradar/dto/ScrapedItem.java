package com.regradar.dto;

import lombok.Builder;
import lombok.Data;
import java.time.LocalDateTime;

// DTO = Data Transfer Object
// Yeh sirf data carry karta hai ek jagah se doosri jagah
// Database se seedha connect nahi — isliye @Entity nahi lagaya
@Data
@Builder
public class ScrapedItem {

    // Website se jo title mila — Arabic mein hoga
    private String titleArabic;

    // Website ka poora content — Arabic text
    private String bodyArabic;

    // Kis URL se mila yeh data
    private String sourceUrl;

    // Kab publish hua tha
    private LocalDateTime publishedAt;
}