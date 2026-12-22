// Problem: Welcome to the CodeChef AI Tutor
// Platform: codechef
// Language: Java
// Verdict: Accepted
// URL: https://www.codechef.com/practice/course/basic-programming-concepts/DIFF500/problems/FLOW004
// Solved on: 2026-12-22T16:20:52.790Z

import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc=new Scanner(System.in);
		int t=sc.nextInt();
		for(int i=0;i<t;i++){
		    int n=sc.nextInt();
		    int last=n%10;
		    int first=n;
		    while(first>=10){
		        first=first/10;
		        
		    }
		    System.out.println(first+last);
		}

	}
}
