/*public class pobsorting2 {
     static void displayarr(int[] arr){
        for( int val:arr){
            System.out.print(val +" ");
        }
        System.out.println();
    }
    static void sortedpos(int[]arr ){
        int x=-1;
        int y=-1;
        for(int i=1;i<arr.length;i++){
            if(arr[i-1]>arr[i]){
                if(x==-1){
                x= i-1;
                y=i;
                
                }
                y=i;
            }
           
        }
        int temp =arr[x];
        arr[x]= arr[y];
       arr[y] = temp;
    }
    public static void main(String[] args) {
        int[]arr={3,10,6,7,5,9,8};
        sortedpos(arr);
        displayarr(arr);
    }
    
}*/
public class pobsorting2 {
    static void displayarr(int[] arr){
        for( int val:arr){
            System.out.print(val +" ");
        }
        System.out.println();
    }
    static void partition(int[]arr){
        int l=0,r= arr.length-1;
        //int pivot=0;
        while (l<r) {
            while (arr[l]<0) {
                l++;  
            }
            while (arr[r]>=0) {
                r--;   
            }
            if(l<r){
                int temp= arr[l];
                arr[l]=arr[r];
                arr[r]=temp;
                l++;
                r--;
            } 
        }

    }

    public static void main(String[] args) {
        int []arr={19,-20,7,-4,-13,11,-5,3};
        partition(arr);
        displayarr(arr);
        
    }
}
