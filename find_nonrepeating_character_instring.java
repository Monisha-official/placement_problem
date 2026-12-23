package string;

import java.util.Scanner;

public class find_nonrepeating_character_instring {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String str=sc.nextLine();
		for(int i=0;i<str.length();i++) {
			char ch=str.charAt(i);
			if(ch==' ') {
				continue;
			}
			if(str.indexOf(ch)==str.lastIndexOf(ch)) {
				System.out.println(ch+" ");
			}
		}
	}

}
