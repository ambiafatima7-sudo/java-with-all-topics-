/*import java.util.*;
public class scndarray {
    static void printarray(int[][]arr){
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]);
            for(int j=0;j<arr[i].length;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println(" ");
        }



    }
    static int[][] findtranpose(int[][] matrix,int r,int c){
        
    }
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter the row");
        int r= sc.nextInt();
        System.out.println("enter columns");
        int s= sc.nextInt();
        int[][]arr=new int[r][s];
        for(int i =0;i<r;i++){
            for(int j=0;j<s;j++){
                arr[i][j]= sc.nextInt();

            }
        }
        printarray(arr);

        
    }
    
}*/


// additon of two matrices
import java.util.*;
public class scndarray { 
    
    //addition of matridces
    static void add(int[][]a,int[][]b, int r1,int c1,int r2,int c2){
        if(r1 !=r2|| c1 !=c2){
            System.out.println("wrong input");
            return;
            
        }
        
        int[][] sum= new int[r1][c1];
        for(int i=0;i<r1;i++){
            for(int j=0;j<c1;j++){
                sum[i][j]= a[i][j]+b[i][j];


            }
        }
        System.out.println("sum of matrix 1 mad matrix 2");
          for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c1; j++) {
                System.out.print(sum[i][j] + " ");
            }
            System.out.println();
        }
    }
        


//multiplication of two matrices
static void multiply(int[][] a,int r1,int c1,int[][ ]b,int r2,int c2){
    if(c1!=r2){
        System.out.println("multiplicatio is not poddiblee");
        return;
    }
    int [][] mul= new int[r1][c2];
    for(int i=0;i<r1;i++){// row number
        for(int j=0;j<c2;j++){// column number
            for(int k=0;k<c1;k++){
                
                 i=1,j=0
                 mul[i][j]= ith row of a* jthcolumn of b
                 
                mul[i][j] += (a[i][k]*b[k][j]);
            }

        }
    }
    System.out.println("mu;tiplication of matrices");
      for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c2; j++) {
                System.out.print(mul[i][j] + " ");
            }
            System.out.println();
        }
    }
     public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter the row");
        int r1= sc.nextInt();
        System.out.println("enter columns");
        int c1= sc.nextInt();
        int[][] a=new int[r1][c1];
        System.out.println("enter the matrices values");
        for(int i =0;i<r1;i++){
            for(int j=0;j<c1;j++){

               a[i][j]= sc.nextInt();

            }
        }
        System.out.println("enter no of rows and columns");
        int r2= sc.nextInt();
        int c2= sc.nextInt();
        int [][] b=new int[r2][c2];
        System.out.println("entre the matrices");
          for(int i =0;i<r2;i++){
            for(int j=0;j<c2;j++){

               b[i][j]= sc.nextInt();

            }
        } 
     //   add(a,b,r1,c1,c2,r2);
     multiply(a,r1,c1,b,r2,c2);     
}
}


