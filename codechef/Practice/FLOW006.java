// Problem: FLOW006
// Platform: codechef
// Language: Java​
// Verdict: Accepted
// URL: https://www.codechef.com/practice/course/basic-math/BASICMATH/problems/FLOW006
// Solved on: 2026-12-26T05:04:15.669Z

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
		    int sum=0;
		    while(n>0){
		        int digit=n%10;
		        sum+=digit;
		        n=n/10;
		    }
		    System.out.println(sum);
		}

	}
}
