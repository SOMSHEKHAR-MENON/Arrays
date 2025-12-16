package intermediate;

import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.IntStream;

public class Arrays01 {
     /*
     * 1. Find	the	Union	and	Intersection	of	the	two	sorted	arrays.
     *
      */

    public static void main(String[] args) {

        Scanner sc  = new Scanner(System.in);
        int size = sc.nextInt();

        int arr[] = IntStream.range(0, size)
                .map(i -> sc.nextInt())
                .toArray();

        System.out.println(Arrays.toString(arr));


    }
}
