package basics;

import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.IntStream;

public class Arrays08 {
    /*
     * 8) Given	an	array	which	consists	of	only	0,	1	and	2.	Sort	the	array	without
            using	any	sorting	algorithm.
     *
     */

    private static void sort012(int[] num) {

        int len = num.length;
        int c0 =0, c1 = 0, c2 = 0;

        for(int i=0; i<len; i++){

            if(num[i] == 0) c0++;
            if(num[i] == 1) c1++;
            if(num[i] == 2) c2++;
        }

        int i = 0;
        while(c0-->0) num[i++] = 0;
        while(c1-- >0) num[i++] = 1;
        while(c2-- >0) num[i++] = 2;

        System.out.println("Sorted Array : " + Arrays.toString(num));
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();

        int num[] = IntStream.range(0, size)
                .map(i-> sc.nextInt())
                .toArray();

        //int[] arr = {1, 2, 0, 1, 2, 0, 1, 0};
        System.out.println("Orginal : " + Arrays.toString(num));
        sort012(num);
        System.out.print("Sorted: ");
        for (int x : num) System.out.print(x + " ");

    }
}
