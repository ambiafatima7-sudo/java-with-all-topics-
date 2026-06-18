package string;
import java.util.*;
public class pallindromestring {
    static boolean ispallindrome(String str){
        int i= 0;
        int j= str.length()-1;
        boolean flag = true;
        while (i<=j){
            if(str.charAt(i)!=str.charAt(j)){
                flag= false;
                
            }
            i++;
            j--;

        } 
      return true;      
        
    }
    public static void main(String[] args) {
        String str="abbd";
        int count=0;
        for(int i=0;i<str.length();i++){
            for(int j=i+1;j<=str.length();j++){
                if(ispallindrome( str.substring(i,j))==true){
                    System.out.println(str.substring( i,j)+"");
                    count++;
                }
            }
        }
        System.out.println("the no of pallindromic substring"+count);
        
    }
    
}
