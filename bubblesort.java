public class bubblesort {

    static void bbsort(int[] a){
        int n= a.length;
        for(int i=0;i<n-1;i++){
            for( int j=i+1;j<n-i-1;j++){
                if(a[j]<a[j+1]){
                    int temp= a[j];
                    a[j] = a[j+1];
                    a[j+1]= temp;

                }
                
            }
        }
    }
    public static void main(String[] args) {
        int[] a={7,66,8,8,4,3};
        bbsort(a);
        for(int i:a){
            System.out.print(i +" ");
        }
    }
}