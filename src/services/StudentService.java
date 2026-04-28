package services;

import exceptions.BusinessException;
import model.Student;
import repository.StudentRepository;
import utils.Validator;

import java.util.List;
import java.util.ArrayList;

public class StudentService {

    private StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public void addStudent(Student student) throws BusinessException {
        if (!Validator.isValidRollNo(student.getRollNo())) {
            throw new BusinessException("Invalid Roll No! Must be a 2-digit integer.");
        }
        if (!Validator.isValidName(student.getName())) {
            throw new BusinessException("Invalid Name! Use letters only.");
        }
        if (!Validator.isValidEmail(student.getEmail())) {
            throw new BusinessException("Invalid Email format.");
        }
        repository.save(student);
    }

    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    public void updateStudentPayment(int roll, double paidAmount) throws BusinessException {
        Student student = repository.findByRoll(roll);

        // Issue 1: Roll no doesn't exist
        if (student == null) {
            throw new BusinessException("Error: Student with Roll No " + roll + " not found!");
        }

        // Issue 2: Overpayment check
        if (paidAmount > student.getDue()) {
            throw new BusinessException("Error: Payment exceeds due amount! Due: " + student.getDue());
        }

        student.updatePayment(paidAmount);
    }

    public List<Student> getStudentsWithDueFees() {

        List<Student> dueStudents = new ArrayList<>();

        for (Student s : repository.findAll()) {

            if (s.getDue() > 0) {
                dueStudents.add(s);
            }
        }

        return dueStudents;
    }
}