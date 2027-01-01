// Problem: diffi-456
// Platform: codechef
// Contest: 500
// Rating/Difficulty: 500
// Language: Java
// Verdict: Accepted
// URL: https://www.codechef.com/practice/course/basic-programming-concepts/DIFF500/problems/BUDGET_
// Solved on: 2027-01-01T13:15:09.887Z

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
		    int spend=sc.nextInt();
		    int expen=sc.nextInt();
		    if(spend>=expen*30){
		        System.out.println("YES");
		    }
		    else{
		        System.out.println("No");
		    }
		}

	}
}
