package com.itgroup.bean;

public class Webtoon {
    private String title; //제목
    private String author; // 작가
    private String genre; // 장르
    private String serialdays; //연재 요일
    private String upserialdate; // 업데이트 날짜
    private double rating; // 평점
    private int ranking; // 순위

    public Webtoon(){}

    @Override
    public String toString() {
        return "Weptoon{" +
                "title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", genre='" + genre + '\'' +
                ", serialdays='" + serialdays + '\'' +
                ", upserialdate='" + upserialdate + '\'' +
                ", rating='" + rating + '\'' +
                ", ranking='" + ranking + '\'' +
                '}';
    }

    public Webtoon(String title, String author, String genre, String serialdays, String upserialdate, double rating, int ranking) {
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.serialdays = serialdays;
        this.upserialdate = upserialdate;
        this.rating = rating;
        this.ranking = ranking;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public String getSerialdays() {
        return serialdays;
    }

    public void setSerialdays(String serialdays) {
        this.serialdays = serialdays;
    }

    public String getUpserialdate() {
        return upserialdate;
    }

    public void setUpserialdate(String upserialdate) {
        this.upserialdate = upserialdate;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public int getRanking() {
        return ranking;
    }

    public void setRanking(int ranking) {
        this.ranking = ranking;
    }
}
