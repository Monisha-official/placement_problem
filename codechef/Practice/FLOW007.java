// Problem: FLOW007
// Platform: codechef
// Language: Java​
// Verdict: Accepted
// URL: https://www.codechef.com/practice/course/logical-problems/DIFF800/problems/FLOW007?tab=statement
// Solved on: 2026-12-22T16:15:06.957Z

import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc=new Scanner(System.in);
		int t=sc.nextInt();
		while(t-->0){
		    int n=sc.nextInt();
		    int rev=0;
		    while(n>0){
		        int digit=n%10;
		        rev=rev*10+digit;
		        n=n/10;
		    }
		    System.out.println(rev);
		}

	}
}
