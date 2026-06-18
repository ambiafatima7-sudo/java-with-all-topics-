package string;
import java.util.*;

public class builder {
    public static void main(String[] args) {
        StringBuilder str= new StringBuilder("helo");
       // str.append(str);
      //  System.out.println(str);
        str.setCharAt(0,'m');
        System.out.println(str);
        System.out.println(str.insert(2, 'y'));
    }
    
}
