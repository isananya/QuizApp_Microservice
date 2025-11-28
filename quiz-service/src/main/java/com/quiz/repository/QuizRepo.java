package com.quiz.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.quiz.model.Quiz;

public interface QuizRepo extends MongoRepository<Quiz,String> {
}