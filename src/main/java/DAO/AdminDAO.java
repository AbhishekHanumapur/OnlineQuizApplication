package DAO;

import Model.Questions;

import java.util.List;

public interface AdminDAO {


    boolean login(String username, String password);


    void addQuestion(Questions question);


    void updateQuestion(int questionId, Questions updatedQuestion);


    void deleteQuestion(int questionId);


    List<Questions> getAllQuestions();

    // 6️⃣ View all users with their quiz scores
    void viewAllUserResults();
}
