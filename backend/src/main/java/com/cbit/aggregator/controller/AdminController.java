package com.cbit.aggregator.controller;

import com.cbit.aggregator.service.ScraperService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final ScraperService scraper;

    public AdminController(ScraperService scraper){
        this.scraper = scraper;
    }

    // POST /api/admin/scrape  -> triggers a manual scraping round
    @PostMapping("/scrape")
    public ResponseEntity<?> triggerScrape() {
        scraper.triggerNow();
        return ResponseEntity.ok().body("scrape-triggered");
    }
}
