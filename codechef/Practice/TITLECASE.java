// Problem: TITLECASE
// Platform: codechef
// Language: Java​
// Verdict: Accepted
// URL: https://www.codechef.com/practice/course/strings/STRINGS/problems/TITLECASE
// Solved on: 2026-12-24T04:15:10.619Z

import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc = new Scanner(System.in);
		
		int t = sc.nextInt();
		sc.nextLine(); // Consume the leftover newline after reading 't'
		
		while (t-- > 0) {
		    String str = sc.nextLine();
		    String[] word = str.split("\\s+");
		    StringBuilder result = new StringBuilder();
		    
		    for (String words : word) {
		        if (!words.isEmpty()) {
		            // Keep all-caps acronyms (like "NLP" or "USA") unchanged
		            if (words.equals(words.toUpperCase())) {
		                result.append(words).append(" ");
		            } else {
		                char first = Character.toUpperCase(words.charAt(0)); // Fixed typo: charAt
		                String rest = words.substring(1).toLowerCase();
		                result.append(first).append(rest).append(" ");
		            }
		        }
		    }
		    
		    // Print once after the for-loop finishes
		    System.out.println(result.toString().trim());
		}
	}
}
