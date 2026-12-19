package arrayproblem;

import java.util.Scanner;

public class count_even_odd {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int[] arr=new int[n];
		int even=0;
		int odd=0;
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
			if(i%2==0) {
				even++;
			}
			else {
				odd++;
			}
			
		}
		System.out.println("even:"+even);
		System.out.println("odd:"+odd);
	}

}
