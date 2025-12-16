package intermediate;

import java.util.Scanner;

public class Arrays03 {
    /*
     * 13. You	are	given	a	list	of	n-1	integers	and	these	integers	are	in	the	range
        of	1	to	n.	There	are	no	duplicates	in	the	list.	One	of	the	integers	is
        missing	in	the	list.	Write	an	efficient	code	to	find	the	missing	integer.
     */

    public static void main(String[] args) {

        /*Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();

        int arr[] = IntStream.range(0, size)
                .map(i -> sc.nextInt())
                .toArray();*/

        int arr[] = {8, 2, 4, 5, 3, 7, 1};

        System.out.println(findMissingNum03(arr));

    }

    private static int findMissingNum03(int[] arr) {

        int len = arr.length + 1;

        int hash[]  = new int[len+1];

        for(int i=0; i < len-1; i++){
            hash[arr[i]]++;
        }

        for(int i=1; i <= len; i++){
            if(hash[i] == 0){
                return i;
            }
        }
        return -1;
    }

    private static int findMissingNum02(int[] arr) {

        int len = arr.length + 1;

        int hash[]  = new int[len+1];

        for(int i=0; i < len-1; i++){
            hash[arr[i]]++;
        }

        for(int i=1; i <= len; i++){
            if(hash[i] == 0){
                return i;
            }
        }
        return -1;
    }

    private static int findMissingNum(int[] arr) {

        int len = arr.length + 1;
        for(int i = 1; i<= len; i++){
            boolean found = false;
            for(int j =0; j<len-1; j++){

                if(arr[j] == i) {
                    found = true;
                    break;
                }
            }
            if(!found) return i;
        }
        return -1;
    }
}
