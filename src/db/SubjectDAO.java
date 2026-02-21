package db;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class SubjectDAO {

    public boolean addSubject(String subjectName) {

        System.out.println("[DAO] Preparing SQL Insert for Subject...");

        String sql = "INSERT INTO subjects(subject_name) VALUES(?)";

        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)) {

            System.out.println("[Database] Connection established.");

            stmt.setString(1, subjectName);

            int rowsAffected = stmt.executeUpdate();

            System.out.println("[DAO] Rows affected: " + rowsAffected);

            return rowsAffected > 0;

        } catch(SQLException e) {
            System.out.println("[DAO] Error during subject insertion.");
            e.printStackTrace();
            return false;
        }
    }

    public void viewSubjects() {

        System.out.println("[DAO] Fetching subjects...");

        String sql = "SELECT * FROM subjects";

        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            java.sql.ResultSet rs = stmt.executeQuery()) {

            System.out.println("\n===== AVAILABLE SUBJECTS =====");

            while(rs.next()) {
                System.out.println("ID: " + rs.getInt("subject_id") +
                                   " | Name: " + rs.getString("subject_name"));
            }

        } catch(Exception e) {
            System.out.println("[DAO] Error fetching subjects.");
            e.printStackTrace();
        }
    }
}