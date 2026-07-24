package com.example.movieform;

public class Movie {

    public static final String TYPE_PREMIUM = "Premium";
    public static final String TYPE_FREE = "Free";

    private int posterResId;
    private String title;
    private float rating;
    private String badge;      // "Premium" or "Free"
    private int year;
    private int durationMinutes;
    private String ageRating;  // "PG-13"
    private String genre;      // "Action"
    private String category;  // "Movie"

    public Movie(int posterResId, String title, float rating, String badge,
                 int year, int durationMinutes, String ageRating,
                 String genre, String category) {
        this.posterResId = posterResId;
        this.title = title;
        this.rating = rating;
        this.badge = badge;
        this.year = year;
        this.durationMinutes = durationMinutes;
        this.ageRating = ageRating;
        this.genre = genre;
        this.category = category;
    }

    public int getPosterResId() { return posterResId; }
    public String getTitle() { return title; }
    public float getRating() { return rating; }
    public String getBadge() { return badge; }
    public int getYear() { return year; }
    public int getDurationMinutes() { return durationMinutes; }
    public String getAgeRating() { return ageRating; }
    public String getGenre() { return genre; }
    public String getCategory() { return category; }
}