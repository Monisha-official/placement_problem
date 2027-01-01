// Problem: INSURANCE
// Platform: codechef
// Language: Java​
// Verdict: Accepted
// URL: https://www.codechef.com/practice/course/basic-programming-concepts/DIFF500/problems/INSURANCE
// Solved on: 2027-01-01T13:53:37.744Z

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
		    if(y>x){
		       System.out.println(x); 
		    }
		    else{
		        System.out.println(y);
		    }
		}

	}
}
