// Problem: diffi-470
// Platform: codechef
// Contest: 500
// Rating/Difficulty: 500
// Language: Java
// Verdict: Accepted
// URL: https://www.codechef.com/practice/course/basic-programming-concepts/DIFF500/problems/COURSEREG?tab=statement
// Solved on: 2027-01-01T13:46:36.247Z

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
		    int m=sc.nextInt();
		    int k=sc.nextInt();
		    int course=m-k;
		    if(course>=n){
		        System.out.println("YES");
		    }
		    else{
		        System.out.println("No");
		    }
		}

	}
}
