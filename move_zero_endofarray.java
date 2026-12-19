package arrayproblem;
import java.util.*;
public class move_zero_endofarray {

	public static void main(String[] args) {
		int arr[]= {0,5,0,3,8,0,2};
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr.length;j++) {
				if(arr[i]!=0) {//non zero number
					int temp=arr[i];
					arr[i]=arr[j];
					arr[j]=temp;
				}
			}
			
		}
		for(int i=0;i<arr.length;i++) {
			System.out.println(arr[i]+" ");
		}
	}

}
