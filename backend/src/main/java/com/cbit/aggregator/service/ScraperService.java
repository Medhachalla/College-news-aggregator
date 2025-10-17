package com.cbit.aggregator.service;

import com.cbit.aggregator.model.Post;
import com.cbit.aggregator.repository.PostRepository;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Service
public class ScraperService {
    private final PostRepository postRepo;
    private final List<String> whitelist;
    private final ExecutorService pool = Executors.newFixedThreadPool(4);

    public ScraperService(PostRepository postRepo, @Value("${app.whitelist:}") List<String> whitelist){
        this.postRepo = postRepo;
        this.whitelist = whitelist;
    }

    @Scheduled(fixedDelayString = "${app.scraper.interval-ms:600000}")
    public void run() {
        if (whitelist == null) return;
        for (String url : whitelist) {
            pool.submit(() -> fetchAndSave(url));
        }
    }

    private void fetchAndSave(String url) {
        try {
            Document doc = Jsoup.connect(url).userAgent("NewsAggregatorBot/1.0").get();
            String title = doc.title();
            String body = doc.body().text();
            Post p = new Post();
            p.setTitle("Scraped: " + (title == null ? url : title));
            p.setBody(body.length() > 2000 ? body.substring(0, 2000) : body);
            p.setFromScraper(true);
            p.setCreatedAt(Instant.now());
            postRepo.save(p);
        } catch (Exception e) {
            System.err.println("Scrape error for " + url + " -> " + e.getMessage());
        }
    }
}

