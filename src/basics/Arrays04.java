package basics;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Arrays04 {

	/*
	 * Write a program to reverse the array.
	 * 
	 */
	
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		int test = sc.nextInt();

		while (test-- > 0) {
			int size = sc.nextInt();
			int arr[] = new int[size];

			for (int i = 0; i < size; i++) {
				arr[i] = sc.nextInt();
			}
			
			//Arrays.sort(arr);
			List<Integer> list = Arrays.stream(arr).boxed().collect(Collectors.toList());
			Collections.reverse(list);
			
			System.out.println("Reverse Arrays Result : " + Arrays.toString(arr));
			System.out.println("Reverse List Result : " + list);
		}
		sc.close();
	}

}
