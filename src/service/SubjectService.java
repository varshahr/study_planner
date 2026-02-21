package service;

import db.SubjectDAO;

public class SubjectService {

    private SubjectDAO subjectDAO = new SubjectDAO();

    public boolean createSubject(String subjectName) {

        // Data Validation
        if(subjectName == null || subjectName.trim().isEmpty()) {
            System.out.println("Validation Failed: Subject name cannot be empty.");
            return false;
        }

        System.out.println("Validation Passed. Forwarding to DAO layer.");

        return subjectDAO.addSubject(subjectName);
    }
}
