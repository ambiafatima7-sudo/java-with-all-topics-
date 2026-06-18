import java.util.*;
public class prefix{
    static void printarray(int[] arr){

    }
    
}
public static void main(String[] args){
    Scanner sc= new Scanner(System.in);
    System.out.print("enter array size");
    int n=sc.nextInt();
    int[] arr= new int[n];
    System.out.println("enter "+ n +"element");
    for(int i=0;i<n;i++ ){
        arr[i]=sc.nextInt();
    }
    System.out.println("input arrray");
    printarray(arr);
    int [] pref = makeprefixsumarray(arr);
}
