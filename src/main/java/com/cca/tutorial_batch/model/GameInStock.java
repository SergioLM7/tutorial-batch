package com.cca.tutorial_batch.model;

public class GameInStock {

    private String title;
    private String disponibility;

    public GameInStock() {
    }

    public GameInStock(String title, String disponibility) {
        this.title = title;
        this.disponibility = disponibility;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getdisponibility() {
        return disponibility;
    }

    public void setdisponibility(String disponibility) {
        this.disponibility = disponibility;
    }

    @Override
    public String toString() {
        return "GameInStock [title=" + getTitle() +
                ", disponibility=" + getdisponibility() +
                "]";
    }
}
