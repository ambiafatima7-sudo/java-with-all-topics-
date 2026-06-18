public class rotatedbinarys {
    /*static int findminimum(int[]arr){
        int st=0;
        int n = arr.length;
        int end= arr.length-1;
          int ans =-1;
    
        while (st<=end) {
            int mid=st+(end-st)/2;
            if(arr[mid]>arr[n-1]){
                st=mid+1;

            }
            else if(arr[mid]<=arr[n-1]){
                ans= mid;
                end=mid-1;
            }
            
        }
        return ans;
    }
   static int search(int []a,int target){
      int st=0;
        int n = a.length;
        int end= a.length-1;
          int ans =-1;
    
        while (st<=end) {
             int mid=st+(end-st)/2;
             if(a[mid]==target){
                return mid;
             }
             else if(a[mid]<a[end]){
                if(target >a[mid]&& target<=a[end]){
                    st=mid+1;
                }
                else{
                    end = mid-1;
                
                }
             }
             else{
                if(target>=a[st] && target<a[mid]){
                    end= mid-1;
                }
                else{
                    st=mid +1;
                }
             }
        }
     return -1;
   }*/
   // for duplicate valuees
   static int search_(int []a,int target){
      int st=0;
        int n = a.length;
        int end= a.length-1;
          int ans =-1;
    
        while (st<=end) {
             int mid=st+(end-st)/2;
             if(a[mid]==target){
                return mid;
             }
             else if(a[st]==a[mid] && a[mid]==a[end]){
                st++;
                end--;

             }
             else if(a[mid]<=a[end]){
                if(target >a[mid]&& target<=a[end]){
                    st=mid+1;
                }
                else{
                    end = mid-1;
                
                }
             }
             else{
                if(target>=a[st] && target<a[mid]){
                    end= mid-1;
                }
                else{
                    st=mid +1;
                }
             }
        }
     return -1;
   }
    public static void main(String[] args) {
        int []a={1,1,1,2,2,3,1};
        int target=2;
       // System.out.println(findminimum(arr));
       System.out.println(search_(a, target));
        
    }
    
}
