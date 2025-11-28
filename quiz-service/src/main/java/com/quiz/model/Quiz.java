package com.quiz.model;
import lombok.Data;

import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection="quiz")
@Data
public class Quiz {

    @Id
    private String id;
    private String title;

    private List<String> questionIds;

}