package com.regradar.controller;

import com.regradar.model.Regulation;
import com.regradar.repository.RegulationRepository;
import com.regradar.service.ScraperOrchestrator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/regulations")
public class RegulationController {

    @Autowired
    private RegulationRepository regulationRepository;

    @Autowired
    private ScraperOrchestrator scraperOrchestrator;

    // GET /api/regulations
    @GetMapping
    public List<Regulation> getAll() {
        return regulationRepository.findAll();
    }

    // POST /api/regulations
    @PostMapping
    public Regulation save(@RequestBody Regulation regulation) {
        return regulationRepository.save(regulation);
    }

    // POST /api/regulations/scrape
    @PostMapping("/scrape")
    public String triggerScrape() {
        scraperOrchestrator.triggerNow();
        return "Scraping started!";
    }

}  // ← closing brace sabse last mein

