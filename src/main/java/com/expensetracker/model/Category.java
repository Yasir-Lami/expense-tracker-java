package com.expensetracker.model;

public class Category {

    private long id;
    private String name;
    private User user;

    public Category(long id, String name, User user) {
        this.id = id;
        this.name = name;
        this.user = user;
    }

    public long getId() {
        return id;
    }
    public void setId(long id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String toString() {
        return "Category [id=" + id + ", name=" + name + "]";
    }
}
