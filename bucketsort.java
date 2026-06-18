import java.util.ArrayList;

public class bucketsort {
    static void displayarr(int[] arr){
        for( float val:arr){
            System.out.print(val +" ");
        }
        System.out.println();
    }
    static void Bucketsort(float[] arr){
        int n = arr.length;
        ArrayList<Float>[]  buckets= new ArrayList[n];
        for(int i=0;i<n;i++){
            buckets[i]= new ArrayList<Float>();
        }
        for(int i=0;i<n;i++){
            int bucketindex = (int) arr[i]*n;
            buckets[bucketindex].add(arr[i]);

        }
        for(int i=0;i<buckets.length;i++){
            Collection.sort(buckets[i]);

        }
        // merge all the bucketss
        int index = 0;
        for(int i=0;i<buckets.length;i++){
            ArrayList<Float> currbucket = buckets[i];
            for(int j=0;j<currbucket.size();j++){
                arr[index++]=currbucket.get(j);
            }
        }
    }
    public static void main(String[] args) {
        float[]arr={0.2f,9.0f,0.5f,0.48f};


    }
    
}
