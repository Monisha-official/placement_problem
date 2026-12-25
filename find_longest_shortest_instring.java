package string;
import java.util.*;
public class find_longest_shortest_instring {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter a sentence: ");
		String str = sc.nextLine().trim();

		if (str.isEmpty()) {
			System.out.println("No strings entered.");
			sc.close();
			return;
		}

		String[] words = str.split("\\s+");

		// Initialize both to the first word
		String longest = words[0];
		String shortest = words[0];

		for (int i = 1; i < words.length; i++) {
			if (words[i].length() > longest.length()) {
				longest = words[i];
			}
			if (words[i].length() < shortest.length()) {
				shortest = words[i];
			}
		}

		System.out.println("Longest string: " + longest);
		System.out.println("Shortest string: " + shortest);
	}

}
