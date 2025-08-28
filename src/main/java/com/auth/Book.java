package com.auth;

class Book {
    final int id;
    final String title;
    final String author;

    Book(int id, String title, String author) {
        this.id = id;
        this.title = title == null ? "" : title;
        this.author = author == null ? "" : author;
    }

    @Override
    public String toString() {
        return id + ": " + title + (author.isEmpty() ? "" : " — " + author);
    }
}
