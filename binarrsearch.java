/*public class binarrsearch {
    static boolean bbsearch(int []arr,int target){
        int n = arr.length;
       int st=0;
       int end=n-1;
       while (st<=end) {
         int mid = (st+end)/2;
         if(arr[mid]==target){
            return true;
        
         }
        else if(target<arr[mid]){
            end= mid-1;

         }
         else{
            st = mid+1;
         }
        
       }
    return false;

    }
    public static void main(String[] args) {
        int []arr={1,2,5,6,8,9};
        int target= 0;
        while (target!=10) {
            System.out.printf("%d exists in arr %b",target,bbsearch(arr, target));
            target++;
            
        }
        System.out.println(bbsearch(arr, target));
        
    }
    
}
// through recursion binarysearch
public class binarrsearch {
    static boolean recbbsearch(int []arr,int st,int end,int target){
            if(st<=end){
                
             int  mid = (st+end)/2;
           if(target==arr[mid]){
              return true;
           }
           else if(target< arr[mid]){
            return recbbsearch(arr, st, mid-1, target);
           }
           else{
            return recbbsearch(arr, mid+1, end, target);
           }
        }
        return false;
        }
        static boolean bbsearch(int []arr,int target){
        int n = arr.length;
       int st=0;
       int end=n-1;
       while (st<=end) {
         int mid = (st+end)/2;
         if(arr[mid]==target){
            return true;
        
         }
        else if(target<arr[mid]){
            end= mid-1;

         }
         else{
            st = mid+1;
         }
        
       }
    return false;

    }
    public static void main(String[] args) {
        int []arr={1,2,5,6,8,9};
        int target= 0;
        while (target!=10) {
          
            System.out.printf("%d exists in arr %b%n",target,bbsearch(arr, target));
            System.out.printf("%d exists in arr %b%n%n",target,recbbsearch(arr,0,arr.length-1, target));
            System.out.println();
            target++;
            
        }
       
        
    }

    
}

// question
public class binarrsearch {
    static int  lastocc(int[] a,int x){
        int st=0 ;
        int end=a.length-1;
        int fo=-1;
        while (st<=end) {
            int mid= st+(end-st)/2;
            if(a[mid]==x){
                fo =mid;
                st = mid+1;

            }
            else if(x<a[mid]){
                end= mid-1;

            }
            else{
                st = mid+1;
            }
            
        }
        return fo;
    }

    public static void main(String[] args) {
        int a[]= {1,2,3,5,6,7,7,7};
        int x= 7;
        System.out.println(lastocc(a, x));
    }
}*/
// next question
public class binarrsearch {
    static int findsquareroot(int x){
        int st =0;
         int end = x;
        int ans = -1;
        while (st<=end) {
          int  mid = st+(end-st)/2;
          int value = mid*mid;
          if(value==x){
            return mid;
          }
          else if(value<x){
            ans = mid;
            st = mid+1;


          }
          else{
            end = mid-1;
          }
            
        }
        return ans;
    }

    public static void main(String[] args) {
        int x = 24;
        System.out.println(findsquareroot(x));
        
    }
}