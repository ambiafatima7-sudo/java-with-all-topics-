/*import java.util.ArrayList;
public class arraylist {
    public static void main(String[] args) {
         Integer i= Integer.valueOf(4);
        System.out.println(i);
        Float f= Float.valueOf(4.5f);
        System.out.println(f);
        ArrayList<Integer> l1= new ArrayList<>();
        // add new element at end
        l1.add(5);
        l1.add(6);
        l1.add(7);
        l1.add(8);
        // get an elemnt at index i
        System.out.println(l1.get(0));
        // print wuth for loop
        for(int i=0;i<l1.size();i++){
            System.out.println(l1.get(i));//5 6 7 8
        }
        // print the array list directly
        System.out.println(l1);//[5 6  7  8]
        //adding element at some index i
        l1.add(1, 100);
        System.out.println(l1);
        // modifying element at index i
        l1.set(1, 10);
        System.out.println(l1);
        // remove  an element at index i
        l1.remove(1);
        System.out.println(l1);
        // removing an element e
        l1.remove(Integer.valueOf(8)); // agr exixt nhi krti to remove nhi kregaa
        System.out.println(l1.remove(Integer.valueOf(7)));// boolean return krta true ya false agr exist krta 

        System.out.println(l1);
        // checking an elemnet  exist
        boolean ans = l1.contains(Integer.valueOf(60));
        System.out.println(ans);
        // if uh dont specify class uou can put anything inside l
        ArrayList l = new ArrayList();
        l.add("pqrs");
        l.add(1);
        l.add(true);
        System.out.println(l);


    }
    
}*/
// quetion to revrese aarraylist ...................
import java.util.ArrayList;
import java.util.Collections;
public class arraylist {

    static void reverse(ArrayList<Integer>list){
        int i=0,j=list.size()-1;
        while (i<j) {
            /* int temp=a;
            a=b;
            b= temp; */
            Integer temp = Integer.valueOf(list.get(i));
            list.set(i, list.get(j));
            list.set(j,temp);


            i++;
            j++;
            
        }



    }
    public static void main(String[] args) {
        ArrayList<Integer> list= new ArrayList<>();
       
         list.add(0);
        list.add(10);
         list.add(3);
        list.add(15);
         list.add(22);
        list.add(20);
        System.out.println("original list" + list);
        Collections.reverse(list);
       // reverse(list);

        System.out.println("reverssed list"+list);
      //  Collections.sort(list);// ascending order mai hosi
         Collections.sort(list,Collections.reverseOrder());
        System.out.println("desecding order"+ list);
        System.out.println("ascending order" + list);
        ArrayList<String> l1= new ArrayList<>();
        l1.add("wecom");
         l1.add("to");
          l1.add("abes");
           l1.add("clg");
           System.out.println("og"+ l1);
           Collections.sort(l1);
           System.out.println("sorted"+l1);
    }
}

