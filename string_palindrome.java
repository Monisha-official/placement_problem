package string;

import java.util.Scanner;

public class string_palindrome {
	public static void  main(String[] args) {
		// a string that reads the exact same forward and backward
		Scanner sc=new Scanner(System.in);
		String str=sc.nextLine();
	    String rev="";
	    for(int i=str.length()-1;i>=0;i--) {
	    	rev=rev+str.charAt(i);
	    }
		if(rev.equals(str)) {
			System.out.println("palindrome");
		}
		else {
			System.out.println("not palindrome");
		}
	}
}
