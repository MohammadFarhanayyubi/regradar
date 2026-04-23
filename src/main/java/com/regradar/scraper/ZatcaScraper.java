package com.regradar.scraper;

import com.regradar.dto.ScrapedItem;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

// @Component matlab Spring is class ko automatically
// manage karega — hume manually object banana nahi padega
@Component
public class ZatcaScraper implements GovSiteScraper {

    // ZATCA ki news page ka URL
    private static final String ZATCA_URL =
            "https://zatca.gov.sa/ar/MediaCenter/News/Pages/default.aspx";

    @Override
    public List<ScrapedItem> scrape() {

        // Yahan result store honge
        List<ScrapedItem> items = new ArrayList<>();

        try {
            // Jsoup se website ka HTML fetch karo
            // bilkul jaise browser karta hai
            Document doc = Jsoup.connect(ZATCA_URL)
                    .userAgent("Mozilla/5.0") // browser ki tarah dikhao apne aap ko
                    .timeout(15000)           // 15 second wait karo response ka
                    .get();

            // HTML mein se news links dhundo
            // yeh selector change ho sakta hai ZATCA ki site ke hisaab se
            Elements newsLinks = doc.select("a[href*='News']");

            for (Element link : newsLinks) {

                String title = link.text().trim();
                String url = link.absUrl("href");

                // Khaali title skip karo
                if (title.isEmpty() || url.isEmpty()) continue;

                // Har item ko ScrapedItem mein daal do
                ScrapedItem item = ScrapedItem.builder()
                        .titleArabic(title)
                        .bodyArabic("") // baad mein full body fetch karenge
                        .sourceUrl(url)
                        .publishedAt(LocalDateTime.now())
                        .build();

                items.add(item);
            }

        } catch (IOException e) {
            // Agar website unreachable ho toh crash mat karo
            // sirf error print karo aur empty list return karo
            System.err.println("ZATCA scrape failed: " + e.getMessage());
        }

        return items;
    }

    @Override
    public String getSourceName() {
        return "ZATCA";
    }
}