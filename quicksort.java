public class quicksort {
    static void displayarr(int[] arr){
        for(int val:arr){
            System.out.print(val +" ");
        }
        System.out.println();
    }
    static void swap(int[] arr, int x,int y){

        int temp= arr[x];
        arr[x]= arr[y];
        arr[y] = temp; 
    }
    static int partition(int []arr,int st,int end){
       int pivot = arr[st];
       int cnt =0;
       for(int i=st+1;i<=end;i++){
        if(arr[i]<=pivot){
            cnt++;  
        }
       }
       int pivotidx = st+cnt;
       swap(arr, st, pivotidx);
       int i = st,j= end;
       while (i<pivotidx && j>pivotidx) {
        while(arr[i]<= pivot){
            i++;
        }
        while (arr[j]>pivot) {
            j--;
        }
        if(i<pivotidx && j>pivotidx){
            swap(arr, i, j);
            i++;
            j--;
        }
       }
       return pivotidx;


    }
    static void quicksort(int[] arr,int st,int end){
        if(st>=end){
            return;
        }
        int pi = partition(arr,st,end);
        quicksort(arr, st, pi-1);
        quicksort(arr, pi+1, end);
    }
    public static void main(String[] args) {
        int [] arr = {1,5,2,3,7,9};
         int n= arr.length;
        System.out.println("array befor sortiong");
        displayarr(arr);
        quicksort(arr,0,n-1);
        System.out.println("array after sorting");
        displayarr(arr);
    }
    
}
