package string;
import java.util.*;

public class leetcode {
    public static void main(String[] args) {
        String str="aaaabbbcceff";
        String ans=""+str.charAt(0);
        int n= str.length();
        int count =1;
        for(int i=1;i<n;i++){
            char cur=str.charAt(i);
            char prev=str.charAt(i-1);
            if(cur==prev){
                count++;
            }
            else{
                if(count>1){
                    ans+=count;
                }
                count=1;
                ans+=cur;
            }

        }
        if(count>1){
            ans+=count;
        }
        System.out.println(ans);
    }
    
}
