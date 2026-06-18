public class selectionsort {
    static void ssort(int[] arr){
        int n = arr.length;
        for(int i=0;i<n-1;i++){
            int minindex= i;
            for(int j=i+1;j<n;j++){
                if(arr[j]<arr[minindex]){
                    minindex = j;

                }
            }
            if(minindex!=i){
            int temp = arr[i];
            arr[i]=arr[minindex];
            arr[minindex]=temp;
            }
        }
    }
    public static void main(String[] args) {
        
        int []arr={20,30,50,10,5,8};
        ssort(arr);
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
    
}
