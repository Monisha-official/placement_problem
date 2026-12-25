package string;

import java.util.Scanner;

public class Count_strings_ending_with_particular_character {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String str=sc.nextLine();
		char particular=sc.next().charAt(0);//only one character
		char target=Character.toLowerCase(particular);
		String words[]=str.split("\\s+");
		int count=0;
		for(String word:words) {
			char last=Character.toLowerCase(word.charAt(word.length()-1));
			if(last==target) {
				count++;
			}
		}
		System.out.println(count);
	}

}
