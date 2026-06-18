import java.util.*;
public class recursive4 {
    static int gcd(int x,int y){ //b y iteration
        while (x%y!=0) {
            int rem = x%y;
            x= y;
            y = rem;
            
        }
        return y; 

    }
    static int rgcd(int x,int y){// by recursion 
        if(y==0){
            return x;
        }
        return rgcd(y, x%y);

    }
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);  
      int x= sc.nextInt();
      int y = sc.nextInt();
      System.out.println(gcd(x, y));
      System.out.println(rgcd(x, y));
    }
}
