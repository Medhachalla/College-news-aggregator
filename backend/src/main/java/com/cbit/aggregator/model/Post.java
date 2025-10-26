package com.cbit.aggregator.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.util.List;

@Document("posts")
public class Post {
    @Id private String id;
    private String ownerType;
    private String ownerId;
    private String title;
    private String body;

    
    private List<String> tags;
    private Instant createdAt = Instant.now();
    private boolean fromScraper = false;

    // NEW: original source URL for scraped posts
    private String sourceUrl;

    // getters/setters
    public String getId(){ return id; }
    public void setId(String id){ this.id = id; }

    public String getOwnerType(){ return ownerType; }
    public void setOwnerType(String ownerType){ this.ownerType = ownerType; }

    public String getOwnerId(){ return ownerId; }
    public void setOwnerId(String ownerId){ this.ownerId = ownerId; }

    public String getTitle(){ return title; }
    public void setTitle(String title){ this.title = title; }

    public String getBody(){ return body; }
    public void setBody(String body){ this.body = body; }


  
    public List<String> getTags(){ return tags; }
    public void setTags(List<String> tags){ this.tags = tags; }

    public Instant getCreatedAt(){ return createdAt; }
    public void setCreatedAt(Instant createdAt){ this.createdAt = createdAt; }

    public boolean isFromScraper(){ return fromScraper; }
    public void setFromScraper(boolean fromScraper){ this.fromScraper = fromScraper; }

    public String getSourceUrl(){ return sourceUrl; }
    public void setSourceUrl(String sourceUrl){ this.sourceUrl = sourceUrl; }
}