package com.library.model;

public class Book {
    private String id;
    private String title;
    private String author;
    private String genre;
    private Publisher publisher;
    private int year;
    private double price;
    private int stock;
    private String type; // NOVEL, TEXTBOOK, COMIC, MAGAZINE, REFERENCE

    public Book(String id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.type = "NOVEL";
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }
    public Publisher getPublisher() { return publisher; }
    public void setPublisher(Publisher publisher) { this.publisher = publisher; }
    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public String getSummary() {
        String status = stock > 0 ? "Disponible" : "Indisponible";
        double discountedPrice = price * 0.9;

        return "[" + id + "] "
                + title.toUpperCase()
                + " par " + author
                + " (" + year + ")"
                + " — " + genre
                + " | " + publisher
                + " | Stock: " + stock
                + " | Prix: " + price + "$ (remisé: " + discountedPrice + "$)"
                + " | " + status;
    }
}
