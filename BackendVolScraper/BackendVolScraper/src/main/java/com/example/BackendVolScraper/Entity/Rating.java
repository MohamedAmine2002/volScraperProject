package com.example.BackendVolScraper.Entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection="rating")
public class Rating {
    @Id
    private String id;
    private int stars;
    private String message;
    private double averageRating;
    private String name;
    private String email;

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Rating() {
    }

    public Rating(String id, int stars, String message, double averageRating, String name, String email) {
        this.id = id;
        this.stars = stars;
        this.message = message;
        this.averageRating = averageRating;
        this.name = name;
        this.email = email;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public int getStars() {
        return stars;
    }

    public void setStars(int stars) {
        this.stars = stars;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public double getAverageRating() {
        return averageRating;
    }

    public void setAverageRating(double averageRating) {
        this.averageRating = averageRating;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Rating{" +
                "id='" + id + '\'' +
                ", stars=" + stars +
                ", message='" + message + '\'' +
                ", averageRating=" + averageRating +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}

