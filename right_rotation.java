package arrayproblem;

public class right_rotation {

	public static void main(String[] args) {
		        int arr[]={10,20,30,40,50};

		        int temp=arr[4];

		        for(int i=4;i>0;i--) {
		            arr[i]=arr[i-1];
		        }

		        arr[0]=temp;

		        for(int i=0;i<5;i++) {
		            System.out.print(arr[i]+" ");
		        }

	}

}