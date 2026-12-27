package arrayproblem;

import java.util.Scanner;

public class Find_percentage_marks_above75{

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter total number of marks (N): ");
		int n = sc.nextInt();

		int[] marks = new int[n];
		int count = 0; // Global counter declared outside the loop

		System.out.println("Enter " + n + " marks:");
		for (int i = 0; i < n; i++) {
			marks[i] = sc.nextInt();

			if (marks[i] > 75) {
				count++;
			}
		}

		// Cast to double to avoid integer division truncating to 0
		double percentage = ((double) count / n) * 100;

		System.out.printf("Percentage of marks above 75: %.2f%%\n", percentage);
		//Because a single % is treated as a placeholder start in printf, writing two percent signs (%%) escapes it so Java prints one actual % character on the screen.

		
	}
}
//With (println), mixing text and variables requires lots of + signs and quotes
//With printf, you drop placeholders (%s, %d) straight into one string
