package string;

import java.util.Scanner;

public class extract_all_numbers_instring {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String str = sc.nextLine();
		
		String result = str.replaceAll("[^\\d]+", " ").trim();
		
		if (!result.isEmpty()) {
			String[] numbers = result.split(" ");
			for (int i = 0; i < numbers.length; i++) {
				System.out.println(numbers[i]);
			}
		}
	}

}
