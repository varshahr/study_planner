package service;

import db.TaskDAO;
import model.Task;

public class TaskService {

    private TaskDAO taskDAO = new TaskDAO();

    public boolean createTask(Task task) {

        System.out.println("[Service] Validating task data...");

        if(task.getTitle() == null || task.getTitle().trim().isEmpty()) {
            System.out.println("[Verification Error] Title cannot be empty.");
            return false;
        }

        if(task.getDueDate() == null) {
            System.out.println("[Verification Error] Due date missing.");
            return false;
        }

        System.out.println("[Service] Validation passed. Moving to DAO...");

        return taskDAO.addTask(task);
    }

    public boolean deleteTask(int id) {

        System.out.println("[Service] Validating delete request...");

        if(id <= 0) {
            System.out.println("[Verification Error] Invalid Task ID.");
            return false;
        }

        System.out.println("[Service] Validation passed. Moving to DAO...");

        return taskDAO.deleteTask(id);
    }

    public void viewAllTasks() {
        taskDAO.showAllTasks();
    }

    public void viewOverdueTasks() {
        taskDAO.showOverdueTasks();
    }
}