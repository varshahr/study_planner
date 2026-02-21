package model;
import java.time.LocalDate;
public class Exam {
private int examid;
private int subject_id;
private LocalDate examDate;
public Exam(int examid, int subject_id, LocalDate examDate) {
	this.examid=examid;
	this.subject_id=subject_id;
	this.examDate=examDate;
}
public int getExamid() {
	return examid;
}
public void setExamid(int examid) {
this.examid=examid;
}
public int getSubjectid() {
	return subject_id;
}
public void setSubjectid(int subject_id) {
this.subject_id=subject_id;
}
public LocalDate getExamDate() {
	return examDate;
}
public void setExamDate(LocalDate examDate) {
	this.examDate=examDate;
}
}
