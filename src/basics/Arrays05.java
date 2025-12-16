package basics;

import java.util.Arrays;
import java.util.Collections;
import java.util.Scanner;
import java.util.stream.IntStream;

public class Arrays05 {
    /*
     * Write a program to sort the given array.
     *
     */

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int limit = sc.nextInt();
        //this is the first commit 01

        int num[] = IntStream.range(0, limit)
                .map(i -> sc.nextInt())
                .toArray();

        Arrays.sort(num);

        System.out.println("Sorted Array : " + Arrays.toString(num));
    }
}
