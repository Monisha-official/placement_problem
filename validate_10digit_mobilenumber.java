package string;

import java.util.Scanner;

public class validate_10digit_mobilenumber {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter mobile number");
		String mobile=sc.nextLine();
		if(mobile.matches("[0-9]{10}")) {// check the number contain exactly 10 digits
			System.out.println("valid mobile number");
		}
		else {
			System.out.println("invalid mobile number");
		}
	}

}
