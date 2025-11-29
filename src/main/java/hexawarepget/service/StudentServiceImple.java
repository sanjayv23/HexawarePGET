package hexawarepget.service;

import java.util.List;

import hexawarepget.dao.StudentDao;
import hexawarepget.dao.StudentDaoImple;
import hexawarepget.model.Student;

public class StudentServiceImple implements StudentService{
    
    // create a object based on interface 
    // not on implementation to support losse coupling 
    // infuture we can able to chnage the entire implementation 
    
    private  StudentDao dao=new StudentDaoImple();
    
    @Override
    public boolean addStudent(Student student) {
        
       return dao.saveStudent(student);
    }

    @Override
    public Student findStudent(int id){
        return dao.findStudent(id);
    }

    @Override
    public List<Student> findAllStudent() {
        return dao.findAllStudent();
    }

    @Override
    public boolean deleteStudent(int id) {
        
        return dao.deleteStudent(id);
    }

    @Override
    public boolean updateStudent(int id, Student student) {
        // TODO Auto-generated method stub
        return dao.updateStudent(id, student);
    }
    

}
