package string;
import java.util.regex.*;

public class regularexpression {
	public static void main(String[] args) {
		//use two class  1.pattern 2.finding
		String s="Hello123";
		//find all numbers(pattern)
		Pattern p=Pattern.compile("[0-9]+");
		//match against input
		Matcher m=p.matcher(s);
		//loop through all matches found 
		if(m.find()) {
			System.out.println("Found Number:"+m.group());
		}
	}
}
