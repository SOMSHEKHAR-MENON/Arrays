package basics;

import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.IntStream;

public class Arrays09 {
    /*
     * 9) Find	the	range	of	the	array.	Range	means	the	difference	between	the
maximum	and	minimum	element	in	the	array.
     *
     */

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();

        int arr[] = IntStream.range(0, size)
                .map(i -> sc.nextInt())
                .toArray();

        Arrays.sort(arr);
        int range = arr[size-1] - arr[0];

        System.out.println("Range of array : " + range);

    }
}
