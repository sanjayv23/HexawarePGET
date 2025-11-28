package hexawarepget.main;

import java.util.List;
import java.util.Scanner;

import hexawarepget.model.Student;
import hexawarepget.service.StudentService;
import hexawarepget.service.StudentServiceImple;

public class App 
{
    private static Scanner scan=new Scanner(System.in);
    private static StudentServiceImple service =new StudentServiceImple();
    public static void main( String[] args )
    {
        while(true){
            System.out.println("1. add student");
            System.out.println("2. find student");
            System.out.println("3. find all student ");
            System.out.println("4. update the student");
            System.out.println("5. delete the student");
            System.out.println("6. exit");
        
        
        
            int ch=scan.nextInt();
            if(ch==6 ) break;

            switch (ch) {
                case 1:
                    System.out.print("Enter the student ID: ");
                    int id=scan.nextInt();
                    System.out.print("Enter the student name: ");
                    scan.nextLine();
                    String name=scan.nextLine();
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
                    System.out.println("id: "+student.getId()+" Name: "+student.getName()+ " Age: "+student.getAge() +" Email: "+student.getEmail());
                    break;
                case 3:
                    System.out.println(" ALLL STUDENT DETAILS ");
                    List<Student> list=service.findAllStudent();
                    for(int i=0;i<list.size();i++){
                        Student s=list.get(i);
                        System.out.println(s.getId()+" "+s.getName()+" "+s.getAge()+" "+s.getEmail());
                    }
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
