import java.util.*;
public class pascalstriangle {
    static void printmatrix(int [][]  matrix){
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[i].length;j++){
                System.out.print(matrix[i][j] +"");
            }
            System.out.println();
        }
    }
    static int[][] pascal(int n){
        int [][] ans= new int[n][];
        for(int i=0;i<n;i++){
            // ith row has i+1 olumns
            /* ans[0]= new int[1]
            ans[1]= new int[2]
             */
            ans[i]= new int[i+1];
            // firs and last elemnt of evry row is 1
            ans[i][0]= ans[i][i]=1;
            for(int j=1;j<i;j++){
                ans[i][j]= ans[i-1][j]+ans[i-1][j-1];
            }

        }
        return ans;
    }
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("enter n");
    int n =sc.nextInt();
    int [][]ans= pascal(n);
    printmatrix(ans);


    
  }  
    
}
