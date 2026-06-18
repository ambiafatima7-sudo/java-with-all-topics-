// print all natural number fromm 1 to n...................
/*import java.util.*;
public class recursion {
    static void printincrease(int n){
    if(n==1){
        System.out.println(n);
        return;
    }
    printincrease(n-1);
    System.out.println(n);
}
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n= sc.nextInt();
        printincrease(n);
    }
    
}
// print all natural number from n to 1.......................................
import java.util.*;
public class recursion {
    static void printdecrease(int n ){
        if(n==1){
            System.out.println(n);
            return;
        }
        System.out.println(n);
         printdecrease(n-1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the value of n");
        int n= sc.nextInt();
        printdecrease(n);
        
    }
}*/
// factorial of no
import java.util.*;
public class recursion {

    static  int factorial(int n){
        if(n==0){
            return 1;
        }
        else{
           return n*factorial(n-1);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the value of n");
        int n= sc.nextInt();
        System.out.println(factorial(n));
    }
}
