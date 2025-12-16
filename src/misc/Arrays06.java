package basics;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Arrays06 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int limit = sc.nextInt();

        int num[] = IntStream.range(0, limit)
                .map(i -> sc.nextInt())
                .toArray();

        System.out.println("The given number array : " + Arrays.toString(num));

        System.out.println("=================================");

        int size = sc.nextInt();

        List<Integer> list = IntStream.range(0,size)
                .map(i -> sc.nextInt())
                .boxed()
                .toList();

        System.out.println("The given List : " + list);

        System.out.println("=================================");

        int[] array = {1, 2, 3, 4, 5};
        List<Integer> list01 = Arrays.stream(array)         // IntStream
                .boxed()                                    // Convert int to Integer
                .collect(Collectors.toList());

        System.out.println("int[] to List<Integer> list01 : " + list01);

        System.out.println("=================================");

        List<Integer> list02 = Arrays.asList(1, 2, 3, 4, 5);
        int[] array02 = list.stream()
                .mapToInt(Integer::intValue)                // Convert Integer to int
                .toArray();

        System.out.println("List<Integer> to int[]: " + Arrays.toString(array02));
        System.out.println("=================================");

        sc.close();
    }

    /*
    Taking int[] arr input from user.
    Taking List<Integer> as input from user
    Convert int[] to List<Integer> and vice versa.


     */
}
