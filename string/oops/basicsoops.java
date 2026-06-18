package string.oops;

public class basicsoops {
    //creating a new data type
    public static class student{
        String name;
        int rno;
        double percent;

    }
    public static void fun(student x){
        System.out.println(x.name);
    }
    public static void change(int x){
        x=7;
        return;
    }
    public static void main(String[] args) {
     /*    student s1 = new student();//declaration
        s1.name="raghav";
        s1.rno=76;
        s1.percent=92.5;
       System.out.println(s1.name);
       // updation
       s1.name="rahul";
       System.out.println(s1.name);*/
       int x =45;
       System.out.println(x);
       change(x);
    }
}