

import java.util.Random;

public class ShuffleTest {
    static Random rand= new Random();
    public static void main(String[] args){
        int n=10;
        int[] arr= new int[n];
        for(int i=0; i<n; i++){
            arr[i]= i+1;
        }
        System.out.println("before shuffle");
        printArray(arr);

        biasedShuffle(arr);

        System.out.println("after shuffle");
        printArray(arr);
    }
    public static void printArray(int[] arr){
        for( int x:arr) {
            System.out.println(x + "");
        }
        System.out.println();
    }

    public static void biasedShuffle(int[] arr){
        for (int i=0;i< arr.length;i++){
            int j = rand.nextInt(arr.length);
            int temp = arr[i];
            arr[i]= arr[j];
            arr[j]=temp;
        }
    }



}
