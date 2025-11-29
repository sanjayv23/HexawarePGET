package hexawarepget.util;

import java.util.Scanner;

public class InputUtil {
    private static Scanner sc=new Scanner(System.in);
    public static int getInt(String msg){
        System.err.println(msg);
        while(!sc.hasNextInt()){
            System.out.println("Invalid ");
            sc.next();
            System.out.println(msg);
        }
        return sc.nextInt();

    }
    public static String getString(String msg){
        System.err.println(msg);
        sc.nextLine();
        String temp=sc.nextLine();
        while(temp.trim().isEmpty()){
            System.out.println("Invalid ");
            
            System.out.println(msg);
            temp=sc.nextLine();
        }
        return temp;

    }
}
