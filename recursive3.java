import java.util.*;
public class recursive3 {
    static int seriessum( int n){
        if(n==0){
            return 0;
        }
        if(n%2==0){
            return seriessum(n-1)-n;
        }else{
            return seriessum(n-1)+ n;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the value of n");
        int n= sc.nextInt();
        seriessum(n);
    }
}
    /*static int sumofdigit(int n){
        if(n>=0 && n<=9 ){
            return n;

        }
            return sumofdigit(n/10)+n%10;
       
      static int countofdigit(int n){
        if(n==0){
            return 0;
        }
        return 1 + countofdigit(n/10);

      }
        
    static int pow( int p, int q){
        if(q==0){
            return 1;
        }
        if(q%2==0){
            int smallpow= pow(p, q/2);
            return smallpow*smallpow;
        }
         int smallpow= pow(p, q/2);
         return p* smallpow*smallpow;

    }

    public static void main(String[] args) {
        );Scanner sc = new Scanner(System.in
        System.out.println("enter the value of p and q");
        int p= sc.nextInt();
       int q= sc.nextInt();
       System.out.println(pow(p, q));

    }
}
    
static void printmultipkes(int n, int k){
    if(k==1){
        System.out.println(n);
        return;
    }
     printmultipkes(n, k-1);
     System.out.println(n*k);
}  */ 
