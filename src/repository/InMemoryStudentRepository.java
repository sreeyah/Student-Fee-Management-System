package repository;

import model.Student;

import java.util.ArrayList;
import java.util.List;

public class InMemoryStudentRepository implements StudentRepository {

    private List<Student> students = new ArrayList<>();

    @Override
    public void save(Student student) {
        students.add(student);
    }

    @Override
    public List<Student> findAll() {
        return students;
    }

    @Override
    public Student findByRoll(int rollNo) {

        for (Student s : students) {

            if (s.getRollNo() == rollNo) {
                return s;
            }
        }

        return null;
    }
}