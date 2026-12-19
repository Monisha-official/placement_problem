package two_dimension_array;

import java.util.Scanner;

public class two_d_array {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int row=sc.nextInt();
		int colu=sc.nextInt();
		int arr[][]=new int[row][colu];
		for(int i=0;i<row;i++) {
			for(int j=0;j<colu;j++) {
				arr[i][j]=sc.nextInt();
			}
		}
		for(int i=0;i<row;i++) {
			for(int j=0;j<colu;j++) {
				System.out.printf(arr[i][j]+" ");
			}
			System.out.println();
		}
	}

}
