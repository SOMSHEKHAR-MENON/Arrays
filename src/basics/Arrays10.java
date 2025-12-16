package basics;

import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.IntStream;

public class Arrays10 {
    /*
     * 10)	Move	all	the	negative	elements	to	one	side	of	the	array.
     *
     */

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();

        int arr[] = IntStream.range(0, size)
                .map(i -> sc.nextInt())
                .toArray();

        Arrays.sort(arr);

        System.out.println(Arrays.toString(arr));

    }
}
