package com.javarush.USTINOVA.quest.model;

public class Answer {
    private int id;
    private String text;
    private String result;

    public Answer(int id, String text, String result) {
        this.id = id;
        this.text = text;
        this.result = result;
    }

    public int getId() {
        return id;
    }

    public String getText() {
        return text;
    }

    public String getResult() {
        return result;
    }
}