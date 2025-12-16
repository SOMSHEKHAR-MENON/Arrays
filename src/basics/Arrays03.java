package basics;

import java.util.Arrays;
import java.util.Scanner;

public class Arrays03 {

	public static void main(String[] args) {

		/*
		 * Find	the	minimum	and	maximum	element	in	an	array
		 * 
		 * 
		 */
		Scanner sc = new Scanner(System.in);
		int test = sc.nextInt();
		
		while(test-- > 0) {
			int size = sc.nextInt();
			int arr[] = new int[size];
			
			for(int i=0; i< size; i++) {
				arr[i] = sc.nextInt();
			}

			Arrays.sort(arr);
			
			System.out.println("MIN : " + arr[0]);
			System.out.println("MAX : " + arr[size-1]);
			System.out.println("ARRAYS : " + Arrays.toString(arr));
		}
		sc.close();
	}

}
