package com.pft.model;

public class Category {

    private String categoryId;
    private String categoryName;
    private TransactionType categoryType;

    public Category() {
    }

    public Category(String categoryId, String categoryName,
                    TransactionType categoryType) {

        this.categoryId = categoryId;
        this.categoryName = categoryName;
        this.categoryType = categoryType;
    }

    public String getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(String categoryId) {
        this.categoryId = categoryId;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public TransactionType getCategoryType() {
        return categoryType;
    }

    public void setCategoryType(TransactionType categoryType) {
        this.categoryType = categoryType;
    }
}