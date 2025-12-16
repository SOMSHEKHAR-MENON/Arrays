package basics;

import java.sql.SQLOutput;
import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.IntStream;

public class Arrays06 {
    /*
     * 6)	Find the Kth largest and Kth smallest number in	an array.
     *
     */

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int k = sc.nextInt();

        int size = sc.nextInt();

        int arr[] = IntStream.range(0, size)
                .map(i -> sc.nextInt())
                .toArray();

        Arrays.sort(arr);

        System.out.println("Given Array : " + Arrays.toString(arr));
        System.out.println("K-th Largest element : " + arr[size-k]);
        System.out.println("K-th Smallest element : " + arr[k-1]);
    }
}
