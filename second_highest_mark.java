package arrayproblem;

import java.util.Scanner;

public class second_highest_mark {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int arr[]=new int[n];
		int largest=Integer.MIN_VALUE;
		int second=Integer.MIN_VALUE;
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
			if(arr[i]>largest) {
				second=largest;
				largest=arr[i];
			}
			else if(arr[i]>second && largest!=arr[i]) {
				second=arr[i];
			}
		}
		System.out.println(second);
	}

}
