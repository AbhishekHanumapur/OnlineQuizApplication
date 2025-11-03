package DAO;

import Util.DBConnection;

import java.sql.*;

public class QuizResultDAOImpl implements QuizResultDAO {
    @Override
    public int saveUser(String name, int age) {
        String sql = "INSERT INTO users(name, age) VALUES (?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, name);
            ps.setInt(2, age);
            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    @Override
    public void saveResult(int userId, int score, int total) {
        String sql = "INSERT INTO quiz_results(user_id, score, total_questions) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ps.setInt(2, score);
            ps.setInt(3, total);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void viewAllResults() {
        String sql = "SELECT u.name, u.age, r.score, r.total_questions, r.date_time FROM users u JOIN quiz_results r ON u.user_id = r.user_id";
        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            System.out.println("\n===== User Scores =====");
            while (rs.next()) {
                System.out.println("Name: " + rs.getString("name") +
                        ", Age: " + rs.getInt("age") +
                        ", Score: " + rs.getInt("score") +
                        "/" + rs.getInt("total_questions") +
                        ", Date: " + rs.getTimestamp("date_time"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
