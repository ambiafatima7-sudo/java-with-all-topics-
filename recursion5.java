public class recursion5 {
   /*   static void printarray(int[]arr,int idx){
        if(idx==arr.length){
            return;
        }
        System.out.println(arr[idx]);
        printarray(arr, idx+1);

    }
    static int maxinarray(int [] arr,int idx){
        if(idx = arr.length-1){
            return arr[idx];
        }
        int smallans= maxinarray( arr[idx], idx+1);
        return Math.max(arr[idx], smallans);
    }
    */
   static int sumofarray(int [] arr, int idx){
    if(idx==arr.length){
        return 0;
    }
    int smallans= sumofarray(arr, idx+1);
    return smallans + arr[idx];
   }
    public static void main(String[] args) {
        int [] arr={5,6,7,8,9};
        System.out.println(sumofarray(arr, 0));
   
    }
}
    