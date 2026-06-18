public class binarysearchpt2 {
    static boolean searchmatrix(int [][]a,int target){
        //no of rows n,no of column m
        int n=a.length, m=a[0].length;
        int st =0,end=n*m-1;
        int mid= st +(end-st)/2;
        int midelt = a[mid/m][mid%m];
        if(midelt==target) return true;
        if(target< midelt){
            end = mid-1;
        }
        else{
            st=mid+1;
        }

      return false;
    } 
    public static void main(String[] args) {
      int[][] matrix={{1,3,5},{7,9,11},{13,15,17}};
      int target=9;
      System.out.println(searchmatrix(matrix, target));


    }
    
}
