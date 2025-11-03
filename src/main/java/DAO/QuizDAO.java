package DAO;

import Model.Questions;

import java.util.List;

public interface QuizDAO {
    List<Questions> getAllQuestions();
    void addQuestion(Questions question);
    void updateQuestion(Questions question);
    void deleteQuestion(int id);
    Questions getQuestionById(int id);
}
