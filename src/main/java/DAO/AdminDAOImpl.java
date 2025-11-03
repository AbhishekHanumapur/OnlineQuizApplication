package DAO;

import Model.Questions;
import Util.DBConnection;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.sql.*;
import java.util.*;

public class AdminDAOImpl implements AdminDAO {
    private static final Logger logger = LoggerFactory.getLogger(AdminDAOImpl.class);

    // Admin login (can also be stored in DB)
    private static final String ADMIN_NAME = "admin";
    private static final String ADMIN_PASSWORD = "admin123";

    @Override
    public boolean login(String username, String password) {
        if (ADMIN_NAME.equals(username) && ADMIN_PASSWORD.equals(password)) {
            logger.info("Admin '{}' logged in successfully", username);
            return true;
        } else {
            logger.warn("Invalid admin credentials for user: {}", username);
            return false;
        }
    }

    @Override
    public void addQuestion(Questions question) {
        String sql = "INSERT INTO questions (question_text, option_a, option_b, option_c, option_d, correct_option) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, question.getQuestionText());
            pstmt.setString(2, question.getOptionA());
            pstmt.setString(3, question.getOptionB());
            pstmt.setString(4, question.getOptionC());
            pstmt.setString(5, question.getOptionD());
            pstmt.setString(6, String.valueOf(question.getCorrectOption()));
            pstmt.executeUpdate();
            logger.info("Question added successfully: {}", question.getQuestionText());
        } catch (SQLException e) {
            logger.error("Error adding question", e);
        }
    }

    @Override
    public void updateQuestion(int questionId, Questions updatedQuestion) {
        String sql = "UPDATE questions SET question_text=?, option_a=?, option_b=?, option_c=?, option_d=?, correct_option=? WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, updatedQuestion.getQuestionText());
            pstmt.setString(2, updatedQuestion.getOptionA());
            pstmt.setString(3, updatedQuestion.getOptionB());
            pstmt.setString(4, updatedQuestion.getOptionC());
            pstmt.setString(5, updatedQuestion.getOptionD());
            pstmt.setString(6, String.valueOf(updatedQuestion.getCorrectOption()));
            pstmt.setInt(7, questionId);

            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                logger.info("Question ID {} updated successfully", questionId);
            } else {
                logger.warn("Question ID {} not found", questionId);
            }
        } catch (SQLException e) {
            logger.error("Error updating question", e);
        }
    }

    @Override
    public void deleteQuestion(int questionId) {
        String sql = "DELETE FROM questions WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, questionId);
            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                logger.info("Question ID {} deleted successfully", questionId);
            } else {
                logger.warn("Question ID {} not found", questionId);
            }
        } catch (SQLException e) {
            logger.error("Error deleting question", e);
        }
    }

    @Override
    public List<Questions> getAllQuestions() {
        List<Questions> list = new ArrayList<>();
        String sql = "SELECT * FROM questions";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Questions q = new Questions(
                        rs.getInt("id"),
                        rs.getString("question_text"),
                        rs.getString("option_a"),
                        rs.getString("option_b"),
                        rs.getString("option_c"),
                        rs.getString("option_d"),
                        rs.getString("correct_option").charAt(0)
                );
                list.add(q);
            }
            logger.info("Fetched {} questions from DB", list.size());
        } catch (SQLException e) {
            logger.error("Error fetching questions", e);
        }
        return list;
    }

    @Override
    public void viewAllUserResults() {
        String sql = "SELECT username, age, score FROM quiz_results";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            System.out.println("\n--- Quiz Results ---");
            while (rs.next()) {
                System.out.printf("User: %-15s | Age: %-5d | Score: %-3d%n",
                        rs.getString("username"),
                        rs.getInt("age"),
                        rs.getInt("score"));
            }
            logger.info("Displayed all user quiz results");
        } catch (SQLException e) {
            logger.error("Error retrieving user results", e);
        }
    }
}
