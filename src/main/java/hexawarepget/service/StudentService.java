package hexawarepget.service;

import java.util.List;

import hexawarepget.model.Student;

public interface StudentService {
    boolean addStudent(Student Student);
    Student findStudent(int id);
    List<Student> findAllStudent();
    boolean deleteStudent(int id);
    boolean updateStudent(int id,Student student);
}
