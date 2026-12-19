package arrayproblem;

import java.util.Scanner;

public class product_of_element {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int[] arr=new int[n];
		int product=1;
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
			product*=arr[i];
		}
		System.out.println(product);
	}

}
