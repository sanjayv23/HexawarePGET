package hexawarepget.dao;

import java.net.ConnectException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import hexawarepget.model.Student;
import hexawarepget.util.DBConnection;

public class StudentDaoImple implements StudentDao {
    

    @Override
    public boolean saveStudent(Student student) {
        String query="insert into student values(?,?,?,?)";
        try(Connection connection=DBConnection.getConnection()){
            PreparedStatement statement=connection.prepareStatement(query);
            statement.setInt(1,student.getId());
            statement.setString(2,student.getName());
            statement.setInt(3,student.getAge());
            statement.setString(4,student.getEmail());
            statement.execute();
            return true;
        }
        catch (Exception e) {
            // TODO: handle exception
            e.printStackTrace();
        }
        return false;
        
    }

    @Override
    public Student findStudent(int id) {
        String query="select * from student where id=?";
        try(Connection connection=DBConnection.getConnection()){
            PreparedStatement statement=connection.prepareStatement(query);
            statement.setInt(1,id);
            
            ResultSet rs=statement.executeQuery();
            rs.next();
            int sid =rs.getInt(1);
            String name=rs.getString(2);
            int age=rs.getInt(3);
            String email=rs.getString(4);

            return new Student(sid, name, age, email);
        }
        catch (Exception e) {
            // TODO: handle exception
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<Student> findAllStudent() {
        // TODO Auto-generated method stub
        String query="select * from student";
        try(Connection connection=DBConnection.getConnection()){
            PreparedStatement statement=connection.prepareStatement(query);
        
            
            ResultSet rs=statement.executeQuery();
            
            List<Student> list=new ArrayList<>();
            while(rs.next()){
                int sid =rs.getInt(1);
                String name=rs.getString(2);
                int age=rs.getInt(3);
                String email=rs.getString(4);
                
                Student s=new Student(sid, name, age, email);
                list.add(s);
                
            }
            return list;
        }
        catch (Exception e) {
            // TODO: handle exception
            e.printStackTrace();
        }
        return new ArrayList<>();
    }

    @Override
    public boolean updateStudent(int id) {
        // TODO Auto-generated method stub
        
        return false;
    }

    @Override
    public boolean deleteStudent(int id) {
        // TODO Auto-generated method stub
        String query="delete  from student where id=?";
        try(Connection connection=DBConnection.getConnection()){
            PreparedStatement statement=connection.prepareStatement(query);
            statement.setInt(1,id);
            
            int row=statement.executeUpdate();
            
            return row>=1;
        }
        catch (Exception e) {
            // TODO: handle exception
            e.printStackTrace();
        }
        return false;
    }
}
