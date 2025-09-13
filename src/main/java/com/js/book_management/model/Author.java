package com.js.book_management.model;

import jakarta.persistence.*;

@Entity
@Table(name = "authors")
public class Author {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(name = "email_id", unique = true)
    private String emailId;

    @Column(length = 1000)
    private String about;

    public Author() {}

    public Author(String name, String emailId, String about) {
        this.name = name;
        this.emailId = emailId;
        this.about = about;
    }

    public Long getId() { return id; }

    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }

    public void setName(String name) { this.name = name; }

    public String getEmailId() { return emailId; }

    public void setEmailId(String emailId) { this.emailId = emailId; }

    public String getAbout() { return about; }

    public void setAbout(String about) { this.about = about; }
}
