package arrayproblem;

public class third_largest_element {

	public static void main(String[] args) {
		int arr[]= {10,20,30,40,50,60,};
		int first=Integer.MIN_VALUE;
		int second=Integer.MIN_VALUE;
		int third=Integer.MIN_VALUE;
		for(int i=0;i<arr.length;i++) {
			if(arr[1]>first) {
				third=second;
				second=first;
				first=arr[i];
				
			}
			else if(arr[i]>second) {
				third=second;
				second=arr[i];
			}
			else if(arr[i]>third) {
				third=arr[i];
			}
			
		}
		System.out.println(third);
	}

}
