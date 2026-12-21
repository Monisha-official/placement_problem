package two_dimension_array;
import java.util.*;
public class sumofdiagonal {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int[][] arr=new int[n][n];
		for(int i=0;i<n;i++) {
			for(int j=0;j<n;j++) {
				arr[i][j]=sc.nextInt();
				
			}
			
		}
		for(int i=0;i<n;i++) {
			for(int j=0;j<n;j++) {
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}
		int primarysum=0;
		int secondarysum=0;
		
		for(int i=0;i<n;i++) {
			primarysum+=arr[i][i];
			secondarysum+=arr[i][n-1-i];
		}
		System.out.println("primary sum"+primarysum);
		System.out.println("secondary sum"+secondarysum);
	}

}
