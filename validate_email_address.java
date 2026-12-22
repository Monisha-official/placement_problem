package string;
import java.util.*;
public class validate_email_address {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter email :");
		String str=sc.nextLine();
		if(str.matches("[a-z0-9._%+-]+@[a-z0-9.-]+\\.[a-z]{2,6}")) {
			System.out.println("valid email");
		}
		else {
			System.out.println("invalid email");
		}
	}

}
