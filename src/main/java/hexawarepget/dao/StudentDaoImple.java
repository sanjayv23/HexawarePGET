package hexawarepget.dao;

import java.net.ConnectException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import hexawarepget.Exception.StudentNotFound;
import hexawarepget.model.Student;
import hexawarepget.util.DBConnection;

public class StudentDaoImple implements StudentDao {
    
    //checked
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

    //checked
    @Override
    public Student findStudent(int id) {
        String query="select * from student where id=?";
        try(Connection connection=DBConnection.getConnection()){
            PreparedStatement statement=connection.prepareStatement(query);
            statement.setInt(1,id);
            
            ResultSet rs=statement.executeQuery();
            if(rs.next()){
            int sid =rs.getInt(1);
            String name=rs.getString(2);
            int age=rs.getInt(3);
            String email=rs.getString(4);

            return new Student(sid, name, age, email);}
            else 
                throw new StudentNotFound("Student not Found with id"+id);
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
        List<Student> list=new ArrayList<>();
        try(Connection connection=DBConnection.getConnection()){
            PreparedStatement statement=connection.prepareStatement(query);
        
            
            ResultSet rs=statement.executeQuery();
            
            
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
    public boolean updateStudent(int id,Student student) {
        String query="update student set name=?,age=?,email=? where id=?";
        try(Connection conn=DBConnection.getConnection();){
            PreparedStatement statement=conn.prepareStatement(query);
            statement.setInt(4, id);
            statement.setString(1,student.getName());
            statement.setInt(2,student.getAge());
            statement.setString(3,student.getEmail());

            statement.executeUpdate();
            return true;
            
        }
        catch(Exception e){
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean deleteStudent(int id) {
        // TODO Auto-generated method stub
        String query="delete  from student where id=?";
        // try(Connection connection=DBConnection.getConnection()){
        //     PreparedStatement statement=connection.prepareStatement(query);
        //     statement.setInt(1,id);
            
        //     int row=statement.executeUpdate();
            
        //     return row>=1;
        // }
        // catch (Exception e) {
        //     // TODO: handle exception
        //     e.printStackTrace();
        // }
        Student student=findStudent(id);
        if(student!=null){
            try(Connection conn=DBConnection.getConnection();){
                PreparedStatement statement=conn.prepareStatement(query);
                statement.setInt(1, id);
                int row=statement.executeUpdate();
                return row>0;
            }
            catch(Exception e){
                e.printStackTrace();
            }
        }
        
        return false;
    }
}
