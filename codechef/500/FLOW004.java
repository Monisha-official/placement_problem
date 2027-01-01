// Problem: diffi-420
// Platform: codechef
// Contest: 500
// Rating/Difficulty: 500
// Language: Java
// Verdict: Accepted
// URL: https://www.codechef.com/practice/course/basic-programming-concepts/DIFF500/problems/FLOW004
// Solved on: 2027-01-01T13:20:54.216Z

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
		    int last=n%10;
		   
		    while(n>=10){
		        n=n/10;
	      	}
	      	int first=n;
		System.out.println(first+last);
		}
	}
}
