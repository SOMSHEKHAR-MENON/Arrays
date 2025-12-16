package basics;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Scanner;

public class Arrrays01 {

	/*
	 * Create an Array of size 10 of integers. Take input from the user for these 10
	 * elements and print the entire array after that.
	 */

	public static void main(String[] args) {

		Scanner in = new Scanner(System.in);
		int x = in.nextInt(); 

		/*
		 * Approach - 01 :
		 * int[] arr = new int[x];
		 * for(int i=0; i<x; i++) { arr[i] = in.nextInt(); }
		 */
		
		// Approach - 02 :
		
		while (x-- > 0) {
			int size = in.nextInt();
			int[] arr = new int[size];

			for (int i = 0; i < size; i++) {

				arr[i] = in.nextInt();
			}
			System.out.println("Arrays : " + Arrays.toString(arr));
		}
		in.close();
	}

}
