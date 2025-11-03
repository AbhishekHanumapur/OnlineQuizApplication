package DAO;

public interface QuizResultDAO {

    // Save new user who takes the quiz — returns generated user_id
    int saveUser(String name, int age);

    // Save the user's quiz result (after finishing quiz)
    void saveResult(int userId, int score, int total);

    // View all users' results (Admin only)
    void viewAllResults();

    // Optionally: view single user result by name (for extension)
    default void viewResultByName(String name) {
        throw new UnsupportedOperationException("Not implemented yet");
    }
}
