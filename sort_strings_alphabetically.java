package string;
import java.util.*;
public class sort_strings_alphabetically {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter a sentence: ");
		String str = sc.nextLine().trim(); // Example: "banana apple cherry date"

		String[] words = str.split("\\s+");

		// Sort alphabetically (use String.CASE_INSENSITIVE_ORDER to ignore capital/lowercase differences)
		Arrays.sort(words, String.CASE_INSENSITIVE_ORDER);

		System.out.println("Sorted strings:");
//		for (String word : words) {
			System.out.print(words + " "); // Output: apple banana cherry date
//		}

	}

}
