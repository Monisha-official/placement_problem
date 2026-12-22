package string;

import java.util.Arrays;

public class anagram {

	public static void main(String[] args) {
		String s1="listen";
		String s2="silent";
		char a[]=s1.toCharArray();
		char b[]=s2.toCharArray();
		Arrays.sort(a);//eilnst
		Arrays.sort(b);//eilnst
		
		if(Arrays.equals(a, b)) {
			System.out.println("anagram");
		}
		else {
			System.out.println("not anagram");
		}
	}

}
