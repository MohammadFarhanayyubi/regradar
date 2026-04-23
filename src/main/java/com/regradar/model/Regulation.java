package com.regradar.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDateTime;

// @Data = automatic getters + setters
// @Builder = Regulation.builder().source("ZATCA").build() style
// @NoArgsConstructor = empty constructor
// @AllArgsConstructor = saare fields wala constructor
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "regulations")
public class Regulation {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column(nullable = false)
    private String source;

    @Column(name = "title_arabic")
    private String titleArabic;

    @Column(name = "title_english")
    private String titleEnglish;

    @Column(columnDefinition = "TEXT")
    private String bodyArabic;

    @Column(columnDefinition = "TEXT")
    private String summaryEnglish;

    private String sector;
    private Integer urgencyScore;
    private String sourceUrl;
    private String contentHash;
    private LocalDateTime scrapedAt;
    private LocalDateTime publishedAt;
}