package string;

import java.util.Scanner;

public class frequency_of_string {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String str=sc.nextLine();
		String words[]=str.split("\\s+");
//		int count=1;
		for(int i=0;i<words.length;i++) {
			if(words[i]==null) {
				continue;
			}
			int count=1;
			for(int j=i+1;j<words.length;j++) {
				if(words[i].equals(words[j])) {
					count++;
					words[j]=null;
				}
			}
			System.out.println(words[i]+" "+count);
		}
		
	}

}
