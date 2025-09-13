package com.js.book_management.model;

import jakarta.persistence.*;

@Entity
@Table(name = "Book")
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;

    private String title;

    @ManyToOne
    @JoinColumn(name = "author_id", nullable = false)
    private Author author;

    private String genre;
    private int publishyear;
    private double price;

    public Book() {}

    public Book(Long Id, String title, Author author, String genre, int publishyear, double price) {
        this.Id = Id;
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.publishyear = publishyear;
        this.price = price;
    }

  
    public Long getId() { return Id; }
    public void setId(Long id) { Id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public Author getAuthor() { return author; }
    public void setAuthor(Author author) { this.author = author; }

    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }

    public int getPublishyear() { return publishyear; }
    public void setPublishyear(int publishyear) { this.publishyear = publishyear; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
}
