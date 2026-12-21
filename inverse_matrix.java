package two_dimension_array;

public class inverse_matrix {

	public static void main(String[] args) {
		double a=1,b=2;
		double c=3,d=4;
		double det=(a*d)-(b*c);
		if (det==0) {
			System.out.println("incerse not exist");
		}
		
	else {
		System.out.println("inverse matrix"); 
		System.out.println(d/det+" "+(-b/det+" "));
		System.out.println(-c/det+" "+(a/det+" "));
		
	}
				
		

	}
}