package basics;

import java.util.Arrays;
import java.util.Scanner;

public class Arrays02 {

	public static void main(String[] args) {
		
		/*
		 * Check	whether	n	is	present	in	an	array	of	size	m	or	not.
		 */
		
		Scanner sc = new Scanner(System.in);
		int test = sc.nextInt();
		
		while(test-- > 0) {
			int inp = sc.nextInt();
			int size = sc.nextInt();
			int arr[] = new int[size];
			
			for(int i=0; i< size; i++) {
				arr[i] = sc.nextInt();
			}
			boolean result = isPresent(arr, inp);
			
			System.out.println("Result : " + result);
		}
		sc.close();
	}
	
	public static boolean isPresent(int arr[], int inp) {
		
		for(int i=0; i < arr.length; i++) {
			if(inp == arr[i]) return true;
		}
		return false;
	}
}
