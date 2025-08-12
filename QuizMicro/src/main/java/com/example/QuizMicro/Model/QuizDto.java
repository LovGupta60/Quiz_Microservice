package com.example.QuizMicro.Model;

import lombok.Data;

@Data
public class QuizDto {

    String categoryName;
    int numq;
    String title;

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public int getNumq() {
        return numq;
    }

    public void setNumq(int numq) {
        this.numq = numq;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}
