package com.cbit.aggregator.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.util.List;

@Document("posts")
public class Post {
    @Id private String id;
    private String title;
    private String body;
    private String clubId;
    private String authorUserId;
    private List<String> tags;
    private Instant createdAt = Instant.now();
    private boolean fromScraper = false;

    // NEW: original source URL for scraped posts
    private String sourceUrl;

    // getters/setters
    public String getId(){ return id; }
    public void setId(String id){ this.id = id; }
    public String getTitle(){ return title; }
    public void setTitle(String title){ this.title = title; }
    public String getBody(){ return body; }
    public void setBody(String body){ this.body = body; }
    public String getClubId(){ return clubId; }
    public void setClubId(String clubId){ this.clubId = clubId; }
    public String getAuthorUserId(){ return authorUserId; }
    public void setAuthorUserId(String authorUserId){ this.authorUserId = authorUserId; }
    public List<String> getTags(){ return tags; }
    public void setTags(List<String> tags){ this.tags = tags; }
    public Instant getCreatedAt(){ return createdAt; }
    public void setCreatedAt(Instant createdAt){ this.createdAt = createdAt; }
    public boolean isFromScraper(){ return fromScraper; }
    public void setFromScraper(boolean fromScraper){ this.fromScraper = fromScraper; }
    public String getSourceUrl(){ return sourceUrl; }
    public void setSourceUrl(String sourceUrl){ this.sourceUrl = sourceUrl; }
}