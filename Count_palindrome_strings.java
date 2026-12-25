package string;

import java.util.Scanner;

public class Count_palindrome_strings {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String str=sc.nextLine();
		String words[]=str.split("\\s+");
		int count=0;
		
		for (String word : words) {
			String rev = ""; // 1. Reset 'rev' for every new word

			// 2. Reverse the characters of the current 'word'
			for (int i = word.length() - 1; i >= 0; i--) {
				rev += word.charAt(i);
			}

			// 3. Compare the word with its reversed characters
			if (rev.equalsIgnoreCase(word)) {
				count++;
			}
		}
		System.out.println(count);
		
	}

}
