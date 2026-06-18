 

public class recursion8 {
   /* static ArrayList<String> getssq(String s){
        ArrayList<String> ans =new ArrayList<>();
        // basecase
       if(s.length()==0){
        ans.add("");

        return ans;
       }


        char curr= s.charAt(0);
        ArrayList<String> smallans= getssq(s.substring(1));// ["bc","b","c",""]
       // ans=["bc","c","b","","abc","ac","ab","a"]
        for(String ss: smallans){
            ans.add(ss);//bc
            ans.add(curr + ss);//abc
        }
        return ans;

    }
    public static void main(String[] args) {
        ArrayList<String> ans= getssq("abc");
        for(String ss: ans){
            System.out.println(ss);
        }
    }
    
}
// next question  .........................
     static void printssq(String s,String currAns){
        if(s.length()==0){
            System.out.println(s);
            return;
        }
        

        char curr=s.charAt(0);// a
        String remString= s.substring(1);//bc
        // curr char-> chooses to be a part of curr
        printssq(remString, currAns + curr);// bc,a
        // curr char->doesnot choose to be
        printssq(remString, currAns);//bc,"" donot include current


     }

    
public static void main(String[] args) {
    printssq("abc", "");
    
}
}
*/
// next quetion
static void subset(int[]a, int n,int idx,int sum){
    if(idx>=n){
        System.out.println(sum);
        return;
    }

    //curr idx + sum
    subset(a, n, idx+1, sum+ a[idx]);// include
    // curr ans
    subset(a, n, idx+1, sum);// exclude

}
public static void main(String[] args) {
    int[] a= {2,4,5};
    subset(a, a.length, 0, 0);
}
}