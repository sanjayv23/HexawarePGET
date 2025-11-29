package hexawarepget.dao;

import java.util.List;

import hexawarepget.model.Student;


public interface StudentDao {
    boolean saveStudent(Student student);
    Student findStudent(int id);
    List<Student> findAllStudent();
    boolean updateStudent(int id,Student student);
    boolean deleteStudent(int id);
}
