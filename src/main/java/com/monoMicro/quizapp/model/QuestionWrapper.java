package com.monoMicro.quizapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Data
public class QuestionWrapper {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private int id;
    private String questionTitle;
    private String optionA;
    private String optionB;
    private String optionC;
    private String optionD;

    public QuestionWrapper(int id, String optionD, String optionC, String optionB, String optionA, String questionTitle) {
        this.id = id;
        this.optionD = optionD;
        this.optionC = optionC;
        this.optionB = optionB;
        this.optionA = optionA;
        this.questionTitle = questionTitle;
    }
}
