package intermediate;

import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.IntStream;

public class Arrays02 {
    /*
     * 1. Find	the	Union	and	Intersection	of	the	two	sorted	arrays.
     * Input:  [1, 2, 3, 4, 5]
     */

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int k = sc.nextInt();
        int size = sc.nextInt();
        k = k % size;

        int arr[] = IntStream.range(0, size)
                .map(x -> sc.nextInt())
                .toArray();


        System.out.println("Org array : " + Arrays.toString(arr));
        /*reverseKRight(arr, 0, size-1);
        reverseKRight(arr, 0, k-1);
        reverseKRight(arr, k, size-1);*/

        reverseKLeft(arr, 0 , k-1);
        reverseKLeft(arr, k , size-1);
        reverseKLeft(arr, 0 , size-1);

        System.out.println("Rotated array : " + Arrays.toString(arr));

    }

    private static void reverseKRight(int[] arr, int start, int end) {

        for(int i=start, j = end; i<j; i++, j--){

            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        }
    }

    private static void reverseKLeft(int[] arr,int start, int end) {

        if(start > end) return;

        int temp = arr[start];
        arr[start] = arr[end];
        arr[end] = temp;

        reverseKLeft(arr, start+1, end-1);
    }

    private static void rotateByLeft(int[] arr) {

        int len = arr.length;
        int first = arr[0];

        for(int i = 0; i<len-1; i++){

            arr[i] = arr[i+1];
        }
        arr[len-1] = first;
    }

    private static void rotateByRight(int[] arr) {

        int len = arr.length;
        int last = arr[len-1];

        for(int i = len-1; i>0; i--){

            arr[i] = arr[i-1];
        }
        arr[0] = last;
    }
}
