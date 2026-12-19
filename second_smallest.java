package arrayproblem;

public class second_smallest {

	public static void main(String[] args) {
		int a[]= {10,20,30,60,70,5};
		int min=Integer.MAX_VALUE;
		int second=Integer.MAX_VALUE;
		for(int i=1;i<a.length;i++) {
			if(a[i]<min) {
				second=min;
				min=a[i];
			}
			else if(a[i]<second) {
				second=a[i];
			}
			
		}
		System.out.println(second);
	}

}
