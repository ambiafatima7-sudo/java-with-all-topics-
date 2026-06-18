/*public class recursion6 {
    // wheather target is present or no
    static boolean search(int[]a,int n,int target,int idx){
       if(idx>= n){
        return false;
       }
       if(a[idx]==target){
        return true;
       }
      return search(a, n, target, idx+1);
    }
    // if target is present return  index but iss ek hi index show hoga  jo first no prr arha hoga jisse target match horha hogaa
     static int findindex(int[]a,int n,int target,int idx){
       if(idx>= n){
        return -1;
       }
       if(a[idx]==target){
        return idx;
       }
      return findindex(a, n, target, idx+1);
    }
    // isme target jisse bhi match vo saare index show horhe hoge
    static void findallindex(int []a,int n,int target,int idx){// 1,2,3,2,2,5
        if(idx>=n){
            return;
        }
        if(a[idx]== target){
            System.out.println(idx);
        }
        findallindex(a, n, target, idx+1);
    }

    public static void main(String[] args) {
        int [] a= {1,2,4,4,4,5,6};
        int target = 4;
        int n= a.length;
     //  if(search(a, a.length, target, 0)){
        //    System.out.println("yes");
      //  }
        //else{
        //    System.out.println("no");
       // }
       // System.out.println(findindex(a, n, target, n));

findallindex(a, n, target, 0);
    }
}
   
*/

//import java.util.ArrayList;
public class recursion6 {
    /* arr-> 1,4,3,4
    target=4
    arr(arraylist)->{1,3} *
    static ArrayList<Integer> allindices(int []a,int n,int target,int idx){
        if(idx>=n){
            return new ArrayList<Integer>();//return empty array list
        }
        ArrayList<Integer> ans = new ArrayList<>();
        if(a[idx]== target){
            ans.add(idx);
        }
        ArrayList<Integer> smallans= allindices(a, n, target, idx+1);
        ans.addAll(smallans);
        return ans;
*/
static boolean sorted(int[]a, int n,int idx){
    if(idx == n-1){
        return true;
    }
    if(a[idx]>a[idx+1]){
        return false;
    }
    return sorted(a, n, idx+1);


}
    
    public static void main(String[] args) {
        int []a={1,2,4,4,5};
        int n = a.length;
        if (sorted(a, n, 0)) {
            System.out.println("Array is sorted");
        } else {
            System.out.println("Array is not sorted");
        }
       
    }
}