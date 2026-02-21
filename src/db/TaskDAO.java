package db;

import model.Task;
import java.sql.*;

public class TaskDAO {

    public boolean addTask(Task task) {

        System.out.println("[DAO] Preparing SQL Insert for Task...");

        String sql = "INSERT INTO tasks(subject_id, title, description, due_date, completed) VALUES (?, ?, ?, ?, ?)";

        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)) {

            System.out.println("[Database] Connection established.");

            stmt.setInt(1, task.getSubjectId());
            stmt.setString(2, task.getTitle());
            stmt.setString(3, task.getDescription());
            stmt.setDate(4, Date.valueOf(task.getDueDate()));
            stmt.setBoolean(5, false);

            int rows = stmt.executeUpdate();

            System.out.println("[DAO] Rows affected: " + rows);

            return rows > 0;

        } catch(Exception e) {
            System.out.println("[DAO] Error inserting task.");
            e.printStackTrace();
            return false;
        }
    }

    public void showAllTasks() {

        System.out.println("[DAO] Fetching all tasks...");

        String sql = "SELECT * FROM tasks";

        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery()) {

            System.out.println("\n===== ALL TASKS =====");

            while(rs.next()) {
                System.out.println("ID: " + rs.getInt("id") +
                                   " | Subject ID: " + rs.getInt("subject_id") +
                                   " | Title: " + rs.getString("title") +
                                   " | Due: " + rs.getDate("due_date") +
                                   " | Completed: " + rs.getBoolean("completed"));
            }

        } catch(Exception e) {
            System.out.println("[DAO] Error fetching tasks.");
            e.printStackTrace();
        }
    }

    public void showOverdueTasks() {

        System.out.println("[DAO] Checking overdue tasks...");

        String sql = "SELECT * FROM tasks WHERE due_date < CURDATE() AND completed = false";

        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery()) {

            System.out.println("\n===== OVERDUE TASKS =====");

            while(rs.next()) {
                System.out.println("ID: " + rs.getInt("id") +
                                   " | Title: " + rs.getString("title") +
                                   " | Due: " + rs.getDate("due_date"));
            }

        } catch(Exception e) {
            System.out.println("[DAO] Error checking overdue tasks.");
            e.printStackTrace();
        }
    }

    public boolean deleteTask(int id) {

        System.out.println("[DAO] Preparing delete operation...");

        String sql = "DELETE FROM tasks WHERE id = ?";

        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)) {

            System.out.println("[Database] Connection established.");

            stmt.setInt(1, id);

            int rows = stmt.executeUpdate();

            System.out.println("[DAO] Rows affected: " + rows);

            return rows > 0;

        } catch(Exception e) {
            System.out.println("[DAO] Error deleting task.");
            e.printStackTrace();
            return false;
        }
    }
}