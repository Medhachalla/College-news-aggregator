package com.cbit.aggregator.service;

import com.cbit.aggregator.model.Post;
import com.cbit.aggregator.model.Club;
import com.cbit.aggregator.repository.PostRepository;
import com.cbit.aggregator.repository.ClubRepository;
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
    private final ClubRepository clubRepo;
    private final List<String> whitelist;
    private final ExecutorService pool = Executors.newFixedThreadPool(4);

    public ScraperService(PostRepository postRepo,
                          ClubRepository clubRepo,
                          @Value("${app.whitelist:}") List<String> whitelist){
        this.postRepo = postRepo;
        this.clubRepo = clubRepo;
        this.whitelist = whitelist;
    }

    @Scheduled(fixedDelayString = "${app.scraper.interval-ms:600000}")
    public void run() {
        if (whitelist == null || whitelist.isEmpty()) return;
        for (String url : whitelist) {
            pool.submit(() -> fetchAndSave(url));
        }
    }

    // Expose public method to trigger manually
    public void triggerNow() {
        run();
    }

    private void fetchAndSave(String url) {
        try {
            Document doc = Jsoup.connect(url).userAgent("NewsAggregatorBot/1.0").get();
            String title = doc.title();
            String body = doc.body().text();
            if (title == null && (body == null || body.isBlank())) return;

            Post p = new Post();
            p.setTitle(title == null || title.isBlank() ? url : title);
            // trim to prevent giant documents — adjust char limits as you prefer
            p.setBody(body.length() > 4000 ? body.substring(0, 4000) : body);
            p.setFromScraper(true);
            p.setSourceUrl(url);
            p.setCreatedAt(Instant.now());

            // Try to associate to club by matching club name in title/body (case-insensitive)
            List<Club> clubs = clubRepo.findAll();
            String combined = (title + " " + body).toLowerCase();
            for (Club c : clubs) {
                if (c.getName() != null && !c.getName().isBlank()) {
                    if (combined.contains(c.getName().toLowerCase())) {
                        p.setClubId(c.getId());
                        break;
                    }
                }
            }

            postRepo.save(p);
            System.out.println("Scraped and saved: " + p.getTitle());
        } catch (Exception e) {
            System.err.println("Scrape error for " + url + " -> " + e.getMessage());
        }
    }
}
