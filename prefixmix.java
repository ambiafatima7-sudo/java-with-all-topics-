import java.util.Scanner;
// prefix sum query
/* 
public class prefixmix {
    static int[] makeprefixsum(int[] arr){
        for(int i=1;i<arr.length;i++){
            arr[i]+=arr[i-1];

        }
        return arr;

    }
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
         System.out.println("enter array size");
         int n= sc.nextInt();
         int []arr=new int[n+1];
         System.out.println("enter"+n+"element");
         for(int i=1;i<=n;i++){
            arr[i]=sc.nextInt();
         }
         int[] prefixsum= makeprefixsum(arr);
         System.out.println("enter the no of queries");
         int q= sc.nextInt();
         while (q-->0) {
            System.out.println("enter range");
            System.out.println("enter l");
            int l= sc.nextInt();
            System.out.println("enter r");
            int r=sc.nextInt();
            int ans=prefixsum[r]-prefixsum[l-1];
            System.out.println("sum"+ans);
         }
    }
    
}
*/
// prefixsum= suffix sum
public class prefixmix {
    static int findarraysum(int[]arr){
         int totalsum=0;
        for(int i=0;i<arr.length;i++){
            totalsum +=arr[i];
        }
     return arr;

    }
    static boolean equalsumpartion(int[]arr){
        int totalsum=findarraysum(arr);
        int prefixsum=0;
        for(int i=0;arr.length;i++){
            prefixsum+=arr[i];
            int suffixsum=totalsum-prefixsum;
            if(suffixsum==prefixsum){
                return true;
            }

        }
        return false; // loop ke bhr haii

      

    }
    public static void main(String[] args) {
         Scanner sc= new Scanner(System.in);
         System.out.println("enter array size");
         int n= sc.nextInt();
         int []arr=new int[n+1];
         System.out.println("enter"+n+"element");
         for(int i=0;i<=n;i++){
            arr[i]=sc.nextInt();
         }
        // int[] prefixsum= makeprefixsum(arr);
        System.out.println("equal partiton possible"+ equalsumpartion(arr));
        
    }

    
}