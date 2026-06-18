public class stringselection {
    static void stringss(String [] fruits){
        int n =fruits.length;
        for(int i=0;i<n;i++){
            int minindex=i;
            for(int j=i+1;j<n;j++){
                if(fruits[j].compareTo(fruits[minindex])<0){
                minindex=j;

            }
        }
        //swap the variable
        String temp =fruits[i];
        fruits[i]=fruits[minindex];
        fruits[minindex]= temp;


    }
    public static void main(String[] args) {
        String[] fruits={"kiwi","mango","apple","banana"};
        stringss(fruits);
        for(String val:fruits){
            System.out.println(val +" ");
        }
    }
    
}
}
