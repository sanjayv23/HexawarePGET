package hexawarepget.main;

import java.util.List;
import java.util.Scanner;

import hexawarepget.model.Student;
import hexawarepget.service.StudentService;
import hexawarepget.service.StudentServiceImple;
import hexawarepget.util.InputUtil;

public class App 
{
    private static Scanner scan=new Scanner(System.in);
    private static StudentService service =new StudentServiceImple();
    public static void main( String[] args )
    {
        while(true){
            System.out.println();

            System.out.println("1. add student");
            System.out.println("2. find student");
            System.out.println("3. find all student ");
            System.out.println("4. update the student");
            System.out.println("5. delete the student");
            System.out.println("6. exit");
        
        
            System.out.print("Enter your Choice of Operation: ");
            int ch=scan.nextInt();
            if(ch==6 ) break;

            switch (ch) {
                case 1:
                    //System.out.print("Enter the student ID: ");
                    int id=InputUtil.getInt("Enter the student Id");

                    //System.out.print("Enter the student name: ");
                    
                    String name=InputUtil.getString("Enter the student name: ");
                    System.out.print("Enter the student age: ");
                    int age=scan.nextInt();
                    System.out.print("Enter the student Email: ");
                    scan.nextLine();
                    String email=scan.nextLine();
                    Student student=new Student(id, name, age, email);
                    if(service.addStudent(student)){
                        System.out.println("STUDENT ADDED SUCCESSFULLY");
                    }
                    else System.out.println("STUDENT DETAILS FAILED");
                    break;
                    
                case 2:
                    System.out.println("enter the ID to find: ");
                    id=scan.nextInt();
                    student=service.findStudent(id);
                    if(student!=null ) System.out.println("id: "+student.getId()+" Name: "+student.getName()+ " Age: "+student.getAge() +" Email: "+student.getEmail());
                    break;
                case 3:
                    System.out.println(" ALL STUDENT DETAILS ");
                    List<Student> list=service.findAllStudent();
                    for(int i=0;i<list.size();i++){
                        Student s=list.get(i);
                        System.out.println(s.getId()+" "+s.getName()+" "+s.getAge()+" "+s.getEmail());
                    }
                    break;
                case 4:
                    System.out.println("enter the ID to update: ");
                    id=scan.nextInt();
                    System.out.print("Enter the student name: ");
                    scan.nextLine();
                    name=scan.nextLine();
                    System.out.print("Enter the student age: ");
                    age=scan.nextInt();
                    System.out.print("Enter the student Email: ");
                    scan.nextLine();
                    email=scan.nextLine();
                    student=new Student(id, name, age, email);
                    boolean res=service.updateStudent(id, student);

                    if(res) System.out.println("Student Details Updated Sucessfully");
                    else System.out.println("Failed to update Student Details");
                    break;
                case 5:
                    System.out.println("enter the ID to delete: ");
                    id=scan.nextInt();
                    if(service.deleteStudent(id)){
                        System.out.println("DELETION IS SUCCESSFULLY");
                    }
                    else System.out.println("DELETION IS NOT SUCCESSFULLY");
                    
                    break;    
                default:
                    break;
            }
        }
    }
}
