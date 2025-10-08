package com.cca.tutorial_batch.model;

public class Game {

    private String title;
    private Integer pegi;
    private Integer stock;

    public Game() {
    }

    public Game(String title, Integer pegi, Integer stock) {
        this.title = title;
        this.pegi = pegi;
        this.stock = stock;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Integer getPegi() {
        return pegi;
    }

    public void setPegi(Integer pegi) {
        this.pegi = pegi;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

    @Override
    public String toString() {
        return "Game [title=" + getTitle() +
                ", pegi=" + getPegi() +
                ", stock=" + getStock() +
                "]";
    }
}
