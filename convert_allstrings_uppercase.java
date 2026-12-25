package string;

import java.util.Scanner;

public class convert_allstrings_uppercase {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String str=sc.nextLine();
		String words[]=str.split("\\s+");
		for(String word:words) {
			String conver=word.toUpperCase();
			System.out.print(conver+" ");
		}
		
	}

}
