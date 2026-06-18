/*import java.util.*;
public class lect21 {
     
    static void printmatrix(int[][] matrix){
        for(int i = 0; i < matrix.length; i++){
            for(int j = 0; j < matrix[i].length; j++){
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }

    static void transposeplace(int [][] matrix ,int n){
        for(int i = 0; i < n; i++){
            for(int j = i + 1; j < n; j++){
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }
    }

    // reverse ONE row
    static void reversearray(int[] arr){
        int i = 0, j = arr.length - 1;
        while(i < j){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
    }

    static void rotate(int[][] matrix, int n){
        transposeplace(matrix, n);  // Step 1: Transpose
        
        // Step 2: Reverse every row after transpose
        for(int i = 0; i < n; i++){
            reversearray(matrix[i]);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of rows and columns:");
        int r = sc.nextInt();
        int c = sc.nextInt();

        if(r != c){
            System.out.println("Rotation by 90° requires a square matrix!");
            return;
        }

        int[][] matrix = new int[r][c];

        System.out.println("Enter " + (r * c) + " values:");
        for(int i = 0; i < r; i++){
            for(int j = 0; j < c; j++){
                matrix[i][j] = sc.nextInt();
            }
        }

        System.out.println("Input matrix:");
        printmatrix(matrix);

        rotate(matrix, r);

        System.out.println("Rotated matrix:");
        printmatrix(matrix);
    }
}
*/
import java.util.*;
p {
      static String comparenumbers(int n,int m){
            if(n<m){
                return "lesser";
            }
            else if(n==m){
                return "equal";
            }
            else
            return "graeter";
        }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the value of n and m");
        int n = sc.nextInt();
        int m = sc.nextInt();
      System.out.println(comparenumbers(n,m));
      
    
    }
}