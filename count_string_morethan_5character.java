package string;
import java.util.*;
public class count_string_morethan_5character {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String str=sc.nextLine();
		String words[]=str.split("\\s+");
		int count=0;
		for(String word:words) {
			if(word.length()>=5) {
				count++;
			}
		}
		System.out.println(count);
	}

}
