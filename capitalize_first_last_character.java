package string;

import java.util.Scanner;

public class capitalize_first_last_character {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String str=sc.nextLine();
		String[] words=str.split("\\s+");
		StringBuilder result=new StringBuilder();
		for(String word:words) {
			if(word.length()==1) {
				result.append(Character.toUpperCase(word.charAt(0)));
				
			}
			else if(word.length()>0){
				char first=Character.toUpperCase(word.charAt(0));
				String middle=word.substring(1,word.length()-1);
				char last=Character.toUpperCase(word.charAt(word.length()-1));
				result.append(first).append(middle).append(last);
			}
			result.append(" ");
		}
		System.out.println(result.toString().trim());
	}

}
