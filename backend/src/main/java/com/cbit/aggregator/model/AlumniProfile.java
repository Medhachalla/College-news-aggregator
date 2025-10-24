package com.cbit.aggregator.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document("alumni")
public class AlumniProfile {
    @Id private String id;
    private String name;
    private String batch;
    private String company;
    private String [] domains;
    private String bio;
    private String contact;

    // getters/setters
    public String getId(){ return id; }
    public void setId(String id){ this.id = id; }
    public String getName(){ return name; }
    public void setName(String name){ this.name = name; }
    public String getBatch(){ return batch; }
    public void setBatch(String Batch){ this.batch = Batch; }
    public String getCompany(){ return company; }
    public void setCompany(String company){ this.company = company; }
    public String [] getDomains(){ return domains; }
    public void  setDomains(String [] domains){ this.domains = domains; }
    public String getBio(){ return bio; }
    public void setBio(String bio){ this.bio = bio; }
    public String getContact(){ return contact; }
    public void setContact(String contact){ this.contact = contact; }
}

