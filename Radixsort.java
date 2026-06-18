public class Radixsort {
    static int findmax(int[]arr){
        int n = arr.length;
        int max = Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            if(arr[i]>max){
                max = arr[i];
            }
        }
        return max;

    }
    static void displayarr(int[] arr){
        for(int val:arr){
            System.out.print(val +" ");
        }
        System.out.println();
    }
    static void Countsort(int[]arr,int place){
          int max = findmax(arr);
          int n = arr.length;
          int[] output= new int[n];
        int[] count = new int[max+1];
        for( int i=0;i<arr.length;i++){
            count[(arr[i]/place)%10]++;
        }
        // make prefix sum of array
        for( int i=1;i<count.length;i++){
            count[i]+= count[i-1];
        }
        // find index of each element
        for( int i= n-1;i>=0;i--){
            int idx = count[(arr[i]/place)%10]-1;
            output[idx]= arr[i];
            count[(arr[i]/place)%10]--;
        }
        // copy of all elemnt of output array
        for(int i=0;i<n;i++){
            arr[i]= output[i];
        }
    }
     static void radixsort(int[]arr){
        int max = findmax(arr);
        //aplly counting sort
        for(int place = 1;max/place>0;place*=10){
            Countsort(arr,place);
        }

     }
     public static void main(String[] args) {
        
        int [] arr={100,267,320,10,30};
        radixsort(arr);
        displayarr(arr);
     }
    
}
