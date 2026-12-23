package string;

import java.util.Scanner;

public class replace_word_to_another_word {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enetr string");
		String str=sc.nextLine();
		System.out.println("Enter old word");
		String old=sc.nextLine();
		System.out.println("Enter new word");
		String newword=sc.next();
		
		String result=str.replaceAll("\\b"+old+"\\b",newword);
		System.out.println(result);
	}

}
