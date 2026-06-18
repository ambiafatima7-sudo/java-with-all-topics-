import java.util.*;
public class transpose {
    static void printmatrix(int[][] matrix){
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[i].length;j++){
                System.out.println(matrix[i][j] + "");
            }
            System.out.println();
        }
    }
    // usig extra array
    static int[][] findtranspose(int[][] matrix,int r,int c){
        int[][] ans= new int[c][r];
        for( int i= 0;i<c;i++){
            for(int j=0;j<r;j++){
                ans[i][j]= matrix[j][i];
            }
        }
        return ans;

    }
    // without using extra array 
    static  void transposeplace(int [][] matrix ,int r, int c){
        for(int i=0;i<c;i++){
            for(int j=i;j<r;j++){
                // using swap method
                int temp= matrix[i][j];
                matrix[i][j]= matrix[j][i];
                matrix[j][i]= temp;
            }
        }

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter no of rows");
        int r= sc.nextInt();
        System.out.println("enter no of columns");
        int c= sc.nextInt();
        int[][]  matrix=new int[r][c];
        int totalelments=r*c;
        System.out.println("enter"+totalelments+"valuse");
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                matrix[i][j]= sc.nextInt();

            }
        }
        System.out.println("\ntnput matrix");
        printmatrix(matrix);
        System.out.println("transpose of matrix");
        transposeplace(matrix, r, c);
        printmatrix(matrix);
       // int[][] ans= findtranspose(matrix, r, c);
        //printmatrix(ans);
        

    }

    
}
