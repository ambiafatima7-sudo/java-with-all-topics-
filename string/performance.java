package string;
import java.util.*;

public class performance {
    public static void main(String[] args) {
     /*  String str="";
        for(int i=1;i<=10;i++){
            str = str+i;

        }
        System.out.println(str);*/
        String s1="hello";
        String s2 ="hello";
        String s3= new String("hello");
        System.out.println(s1==s2);// yaha true ayyegaa
        System.out.println(s1==s3);//false ajyeaga
        // isliye hmm equals ka use krenge
    }
    
}
