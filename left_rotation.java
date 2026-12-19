package arrayproblem;

public abstract class left_rotation {
//to convert the 1st two values to last
	public static void main(String[] args) {
		int arr[]= {1,2,3,4,5};
		int n=arr.length;
		int k=2;//rotation time
		for(int i=1;i<=k;i++) {
			int first=arr[0];
			for(int j=0;j<n-1;j++) {
				arr[j]=arr[j+1];
				
			}
			arr[n-1]=first;
			
		
		}
		for(int j=0;j<n;j++)
		System.out.println(arr[j]+" ");
			
		}
		
		
		

	}