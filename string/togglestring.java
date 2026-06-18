package string;
import java.util.*;

public class togglestring {
    public static void main(String[] args) {
        StringBuilder str= new StringBuilder("physicss walaa");
         for(int i=0;i<str.length();i++){
            boolean flag= true;
            char ch = str.charAt(i);
            int asci = (int)ch;
           
            if(asci>=97){
                flag= false;
                
            }
            if(flag==true){
                asci+=32;
             char dh=(char)asci;
            str= str.substring(0,i) + dh + str.substring(i+1);
            
            }
            else{
                asci-=32;
                char dh=(char)asci;
                str.setCharAt(i, dh);
            }


        }
        System.out.println(str);
    }
}
