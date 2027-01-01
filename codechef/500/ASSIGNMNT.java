// Problem: diffi-468
// Platform: codechef
// Contest: 500
// Rating/Difficulty: 500
// Language: Java
// Verdict: Accepted
// URL: https://www.codechef.com/practice/course/basic-programming-concepts/DIFF500/problems/ASSIGNMNT
// Solved on: 2027-01-01T13:35:57.408Z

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
		  
		    int x=sc.nextInt();
		    int y=sc.nextInt();
		    int z=sc.nextInt();
		    if(x*y<=z*24*60){
		        System.out.println("YES");
		    }
		    else{
		        System.out.println("No");
		    }
		}

	}
}
