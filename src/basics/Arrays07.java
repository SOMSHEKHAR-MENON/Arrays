package basics;

import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.IntStream;

public class Arrays07 {
    /*
     * 7) Given	an number n. Find the number of	occurrences	of n in	the	array.
     *
     */

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int size = sc.nextInt();
        int arr[] = IntStream.range(0, size)
                .map(i -> sc.nextInt())
                .toArray();

        long count = Arrays.stream(arr)
                .filter(x -> x == n)
                .count();

        System.out.println("Frequency of element "+ n + " : " + count);
    }
}
