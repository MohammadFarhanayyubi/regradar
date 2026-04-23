package com.regradar.service;

import com.regradar.dto.AiEnrichment;
import com.regradar.dto.ScrapedItem;
import com.regradar.model.Regulation;
import com.regradar.repository.RegulationRepository;
import com.regradar.scraper.GovSiteScraper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@EnableScheduling
public class ScraperOrchestrator {

    @Autowired
    private List<GovSiteScraper> scrapers;

    @Autowired
    private RegulationRepository regulationRepository;

    // AI enrichment service inject karo
    @Autowired
    private AiEnrichmentService aiEnrichmentService;

    @Scheduled(cron = "0 0 */6 * * *")
    public void runAll() {
        System.out.println("Scraping started: " + LocalDateTime.now());

        for (GovSiteScraper scraper : scrapers) {
            System.out.println("Running: " + scraper.getSourceName());

            List<ScrapedItem> items = scraper.scrape();
            System.out.println("Found " + items.size()
                    + " items from " + scraper.getSourceName());

            for (ScrapedItem item : items) {
                saveItem(item, scraper.getSourceName());
            }
        }

        System.out.println("Scraping completed: " + LocalDateTime.now());
    }

    private void saveItem(ScrapedItem item, String source) {

        // Duplicate check — same URL pehle se hai toh skip karo
      //  if (regulationRepository.existsBySourceUrl(item.getSourceUrl())) {
        //    System.out.println("Skipping duplicate: " + item.getTitleArabic());
          //  return;
        //}

        System.out.println("Enriching with AI: " + item.getTitleArabic());

        // AI ko bhejo — summary, sector, urgency score wapas aayega
        AiEnrichment enrichment = aiEnrichmentService.enrich(
                item.getTitleArabic(),
                item.getBodyArabic()
        );

        System.out.println("AI result — sector: " + enrichment.getSector()
                + " | urgency: " + enrichment.getUrgencyScore()
                + " | summary: " + enrichment.getSummaryEnglish());

        // Ab save karo — AI ka data bhi saath mein
        Regulation regulation = Regulation.builder()
                .source(source)
                .titleArabic(item.getTitleArabic())
                .bodyArabic(item.getBodyArabic())
                .sourceUrl(item.getSourceUrl())
                .publishedAt(item.getPublishedAt())
                .scrapedAt(LocalDateTime.now())
                // AI ne diya
                .summaryEnglish(enrichment.getSummaryEnglish())
                .sector(enrichment.getSector())
                .urgencyScore(enrichment.getUrgencyScore())
                .build();

        regulationRepository.save(regulation);
        System.out.println("Saved: " + item.getTitleArabic());
    }

    public void triggerNow() {
        runAll();
    }
}