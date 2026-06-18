package string.oops;
import java.util.*;

public class claass {

    static void addMatrices(int[][] a, int[][] b, int r1, int r2, int c1, int c2) {
        if (r1 != r2 || c1 != c2) {
            System.out.println("Wrong input! Matrices dimensions must be same.");
            return;
        }
        int[][] sum = new int[r1][c1];

        for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c1; j++) {
                sum[i][j] = a[i][j] + b[i][j];
            }
        }
        System.out.println("Sum of matrices:");
        for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c1; j++) {
                System.out.print(sum[i][j] + " ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of rows:");
        int r1 = sc.nextInt();
        System.out.println("Enter number of columns:");
        int c1 = sc.nextInt();
        int[][] a = new int[r1][c1];
        int[][] b = new int[r1][c1];

        System.out.println("Enter elements of first matrix:");
        for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c1; j++) {
                a[i][j] = sc.nextInt();
            }
        }
        System.out.println("Enter elements of second matrix:");
        for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c1; j++) {
                b[i][j] = sc.nextInt();
            }
        }
        addMatrices(a, b, r1, r1, c1, c1);
    }
}/*
public class claass {
    

    public static void main(String[] args) {
        int [][] arr={{1,2,3},{4,5},{6,7,8}};
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
         
    }
}
*/