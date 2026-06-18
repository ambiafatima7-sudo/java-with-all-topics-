/*import java.util.*;
public class sparsemagtrix {
    static void printmatrix(int [][] matrix){
    for(int i=0;i<matrix.length;i++){
        for(int j=0;j<matrix[i].length;j++){
            System.out.print(matrix[i][j]+"");
        }
    }
    System.out.println();
}   

static void printsparse(int [][] matrix,int r,int c){
    int toprow=0, bottomrow=r-1,leftcol=0,rightcol=c-1;
    int totalelements=0;
    while (totalelements<r*c) {
        //toprow-> leftcol to rightcol
        for(int j= leftcol;j<=rightcol&& totalelements<r*c;j++){
            System.out.print(matrix[toprow][j]+" ");
            totalelements++;
        }
        toprow++;

        // rightcol->toprow to bottomrow
        for(int i= toprow;i<=bottomrow && totalelements<r*c;i++){
            System.out.print(matrix[i][rightcol]+" ");
             totalelements++;
        }
        rightcol--;

        //bottm =row->rightcol to leftcol
        for(int j= rightcol;j<=leftcol&& totalelements<r*c;j--){
            System.out.print(matrix[bottomrow][j]+" ");
           totalelements++;
        }
        bottomrow--;

        //leftcol-> bottomrow to toprow
        for(int i=bottomrow;i>=toprow && totalelements<r*c;i--){
            System.out.print(matrix[i][leftcol]+" ");
            totalelements++;

        }
        leftcol++;

        
    }
     

}
public static void main(String[] args) {
    Scanner sc = new Scanner (System.in);
    System.out.println("enter no of rows and columns");
    int r= sc.nextInt();
    int c= sc.nextInt();
    int [][ ]matrix = new int[r][c];
    int total= r*c;
    System.out.println("enter"+total+"values");
    for(int i=0;i<r;i++){
        for(int j=0;j<c;j++){
            matrix[i][j]= sc.nextInt();
        
        }
    }
System.out.println("input marix");
printmatrix(matrix);
System.out.println("spiral order");
printsparse(matrix, r, c);
    
}

}*/
import java.util.*;
public class sparsemagtrix {
    static void printmatrix(int [][] matrix){
    for(int i=0;i<matrix.length;i++){
        for(int j=0;j<matrix[i].length;j++){
            System.out.print(matrix[i][j]+"");
        }
    }
    System.out.println();
}   

static int [][]  generatespiral(int n){
    int[][] matrix= new int[n][n];
    int toprow=0, bottomrow=n-1,leftcol=0,rightcol=n-1;
    int curr=1;
    while (curr<n*n) {
        //toprow-> leftcol to rightcol
        for(int j= leftcol;j<=rightcol&& curr<=n*n;j++){
            matrix[toprow][j]=curr++;

        }
        toprow++;

        // rightcol->toprow to bottomrow
        for(int i= toprow;i<=bottomrow && curr<n*n;i++){
            matrix[i][rightcol]=curr++;
            
        }
        rightcol--;

        //bottm =row->rightcol to leftcol
        for(int j= rightcol;j<=leftcol&& curr<n*n;j--){
            matrix[bottomrow][j]=curr++;
           
        }
        bottomrow--;

        //leftcol-> bottomrow to toprow
        for(int i=bottomrow;i>=toprow && curr<=n*n;i--){
            matrix[i][leftcol]=curr++;
            

        }
        leftcol++;

        
    }
     
return  matrix;
}
public static void main(String[] args) {
    Scanner sc = new Scanner (System.in);
   System.out.println("enter n");
   int n= sc.nextInt();
   int [][] matrix= generatespiral(n);
   printmatrix(matrix);
}

}