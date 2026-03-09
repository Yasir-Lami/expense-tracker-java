package com.expensetracker.model;


import java.math.BigDecimal;
import java.time.LocalDate;

public class Expense {

    private long id;
    private String title;
    private BigDecimal amount;
    private LocalDate date;
    private String description;
    private Category category;
    private User user;

    public Expense(long id, String title, BigDecimal amount, LocalDate date, String description, Category category, User user) {
        this.id = id;
        this.title = title;
        this.amount = amount;
        this.date = date;
        this.description = description;
        this.category = category;
        this.user = user;
    }

    public long getId() {
        return id;
    }
    public void setId(long id) {
        this.id = id;
    }
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public BigDecimal getAmount() {
        return amount;
    }
    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }
    public LocalDate getDate() {
        return date;
    }
    public void setDate(LocalDate date) {
        this.date = date;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public Category getCategory() {
        return category;
    }
    public void setCategory(Category category) {
        this.category = category;
    }
    public User getUser() {
        return user;
    }
    public void setUser(User user) {
        this.user = user;
    }

    public String toString() {
        return "Expense [id=" + id + ", title=" + title + ", amount=" + amount + ", date=" + date+ ", description=" + description + ", category=" + category.getName() +", userId=" + user.getName() + "]";
    }

}
