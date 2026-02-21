package main;

import db.SubjectDAO;
import model.Task;
import service.TaskService;

import java.time.LocalDate;
import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        SubjectDAO subjectDAO = new SubjectDAO();
        TaskService taskService = new TaskService();

        while(true) {

            System.out.println("\n===== SMART ACADEMIC TASK MANAGER =====");
            System.out.println("1. Add Subject");
            System.out.println("2. View Subjects");
            System.out.println("3. Add Task");
            System.out.println("4. View All Tasks");
            System.out.println("5. View Overdue Tasks");
            System.out.println("6. Delete Task");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch(choice) {

                case 1:
                    System.out.println("[Controller] Add Subject Request");
                    System.out.print("Enter Subject Name: ");
                    String subjectName = sc.nextLine();
                    subjectDAO.addSubject(subjectName);
                    break;

                case 2:
                    System.out.println("[Controller] View Subjects Request");
                    subjectDAO.viewSubjects();
                    break;

                case 3:
                    System.out.println("[Controller] Add Task Request");
                    subjectDAO.viewSubjects();

                    System.out.print("Enter Subject ID: ");
                    int subjectId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Task Title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter Task Description: ");
                    String description = sc.nextLine();

                    System.out.print("Enter Due Date (YYYY-MM-DD): ");
                    String dateInput = sc.nextLine();

                    Task task = new Task(subjectId, title, description, LocalDate.parse(dateInput));

                    taskService.createTask(task);
                    break;

                case 4:
                    taskService.viewAllTasks();
                    break;

                case 5:
                    taskService.viewOverdueTasks();
                    break;

                case 6:
                    System.out.print("Enter Task ID to delete: ");
                    int id = sc.nextInt();
                    taskService.deleteTask(id);
                    break;

                case 7:
                    System.exit(0);
            }
        }
    }
}