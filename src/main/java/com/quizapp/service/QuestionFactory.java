package com.quizapp.service;
import com.quizapp.model.*;
import java.util.*;
public class QuestionFactory {
    public Question createTrueFalse(String id, String text, boolean answer) {
        return new TrueFalseQuestion(id,text,1,answer);
    }
}
