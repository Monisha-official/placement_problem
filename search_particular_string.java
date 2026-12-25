package string;

import java.util.Scanner;

public class search_particular_string {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String str=sc.nextLine();
		String words[]=str.split("\\s+");
		String target=sc.nextLine();
		int found=-1;
		for(int i=0;i<words.length;i++) {
			if(words[i].equals(target)) {
				found=i;
				break;
			}
		}
		System.out.println("String found at index: "+found);
	}

}
