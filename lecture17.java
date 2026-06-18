public class lecture17 {
    static int lastrept(int []arr){
        int n= arr.length;
        for(int i=n-1;i>=0;i--){
            for(int j=i-1;j>=0;j--){
                if(arr[j]==arr[i]){
                    return arr[i];
                }
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int []arr={1,3,4,5,8,3,3};
        System.out.println(lastrept(arr));
        
    }
}