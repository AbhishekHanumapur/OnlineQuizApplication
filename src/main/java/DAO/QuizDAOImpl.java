package DAO;

import Model.Questions;
import Util.DBConnection;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.sql.*;
import java.util.*;

public class QuizDAOImpl implements QuizDAO {
    private static final Logger logger = LoggerFactory.getLogger(QuizDAOImpl.class);

    @Override
    public List<Questions> getAllQuestions() {
        List<Questions> questions = new ArrayList<>();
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
                questions.add(q);
            }
        } catch (SQLException e) {
            logger.error("Error fetching questions", e);
        }
        return questions;
    }

    @Override
    public void addQuestion(Questions question) {
        String sql = "INSERT INTO questions (question_text, option_a, option_b, option_c, option_d, correct_option) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, question.getQuestionText());
            ps.setString(2, question.getOptionA());
            ps.setString(3, question.getOptionB());
            ps.setString(4, question.getOptionC());
            ps.setString(5, question.getOptionD());
            ps.setString(6, String.valueOf(question.getCorrectOption()));
            ps.executeUpdate();
            logger.info("Question added successfully");
        } catch (SQLException e) {
            logger.error("Error adding question", e);
        }
    }

    @Override
    public void updateQuestion(Questions question) {
        String sql = "UPDATE questions SET question_text=?, option_a=?, option_b=?, option_c=?, option_d=?, correct_option=? WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, question.getQuestionText());
            ps.setString(2, question.getOptionA());
            ps.setString(3, question.getOptionB());
            ps.setString(4, question.getOptionC());
            ps.setString(5, question.getOptionD());
            ps.setString(6, String.valueOf(question.getCorrectOption()));
            ps.setInt(7, question.getId());
            ps.executeUpdate();
            logger.info("Question updated successfully");
        } catch (SQLException e) {
            logger.error("Error updating question", e);
        }
    }

    @Override
    public void deleteQuestion(int id) {
        String sql = "DELETE FROM questions WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
            logger.info("Question deleted successfully");
        } catch (SQLException e) {
            logger.error("Error deleting question", e);
        }
    }

    @Override
    public Questions getQuestionById(int id) {
        String sql = "SELECT * FROM questions WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Questions(
                        rs.getInt("id"),
                        rs.getString("question_text"),
                        rs.getString("option_a"),
                        rs.getString("option_b"),
                        rs.getString("option_c"),
                        rs.getString("option_d"),
                        rs.getString("correct_option").charAt(0)
                );
            }
        } catch (SQLException e) {
            logger.error("Error fetching question by id", e);
        }
        return null;
    }
}
