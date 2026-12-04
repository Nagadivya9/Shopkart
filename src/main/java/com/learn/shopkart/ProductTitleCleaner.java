package com.learn.shopkart;

public class ProductTitleCleaner {

    public String clean(String title) {
        if(title == null || title.isBlank()) {
            return "";
        }
        String trimmed = title.trim();
        return trimmed.substring(0, 1).toUpperCase() + trimmed.substring(1);
    }
}