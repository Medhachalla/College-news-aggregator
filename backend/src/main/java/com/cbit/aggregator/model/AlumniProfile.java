package com.cbit.aggregator.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document("alumni")
public class AlumniProfile {
    @Id private String id;
    private String name;
    private String Batch;
    private String Company;
    private String Domains;
    private String bio;
    private String Contact;

    // getters/setters
    public String getId(){ return id; }
    public void setId(String id){ this.id = id; }
    public String getName(){ return name; }
    public void setName(String name){ this.name = name; }
    public String getBatch(){ return Batch; }
    public void setBatch(String Batch){ this.Batch = Batch; }
    public String getCompany(){ return Company; }
    public void setCompany(String company){ this.Company = company; }
    public String getDomains(){ return Domains; }
    public void setDomains(String domains){ this.Domains = domains; }
    public String getBio(){ return bio; }
    public void setBio(String bio){ this.bio = bio; }
    public String getContact(){ return Contact; }
    public void setContact(String contact){ this.Contact = contact; }
}

