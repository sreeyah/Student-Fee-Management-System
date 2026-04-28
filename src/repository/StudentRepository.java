package repository;

import model.Student;
import java.util.List;

public interface StudentRepository {

    void save(Student student);

    List<Student> findAll();

    Student findByRoll(int rollNo);
}