package model;
import java.time.LocalDate;
public class Task {

    private int id;
    private int subjectId;
    private String title;
    private String description;
    private LocalDate dueDate;
    private boolean completed;

    public Task(int subjectId, String title, String description, LocalDate dueDate) {
        this.subjectId = subjectId;
        this.title = title;
        this.description = description;
        this.dueDate = dueDate;
        this.completed = false;
    }

    public int getSubjectId() { return subjectId; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public LocalDate getDueDate() { return dueDate; }
    public boolean isCompleted() { return completed; }
}