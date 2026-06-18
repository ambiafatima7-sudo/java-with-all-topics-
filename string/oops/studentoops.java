package string.oops;
import java.util.Scanner;


public class studentoops {
public  static class student{
    String name;
    private int rollno;
    double percent;
}


public static void change(student s){
    s.name="rohan";

}
public static void main(String[]args){
    student s1= new student();
    s1.name="ambia";
    s1.percent=92.1;
    s1.rollno=76;// not allowed kyuki hmm private likh chuke haii

}
    
}