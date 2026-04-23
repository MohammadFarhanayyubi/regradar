package com.regradar.scraper;

import com.regradar.dto.ScrapedItem;
import java.util.List;

// Interface = blueprint/contract
// Har scraper ko yeh do kaam karne hi honge
// chahe ZATCA ho ya MISA ya koi aur
public interface GovSiteScraper {

    // Scrape karo aur items return karo
    List<ScrapedItem> scrape();

    // Batao kis source ke ho — "ZATCA" ya "MISA"
    String getSourceName();
}