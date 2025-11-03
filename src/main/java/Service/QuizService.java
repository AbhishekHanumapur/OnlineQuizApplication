package Service;

import Model.Questions;

import java.util.List;

public interface QuizService {
    List<Questions> getAllQuestions();
    void startQuiz();
}