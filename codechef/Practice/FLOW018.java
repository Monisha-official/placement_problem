// Problem: Welcome to the CodeChef AI Tutor
// Platform: codechef
// Language: Java
// Verdict: Accepted
// URL: https://www.codechef.com/practice/course/logical-problems/DIFF800/problems/FLOW018
// Solved on: 2026-12-20T12:00:35.936Z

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
	        long fact=1;
	        for(int i=1;i<=n;i++){
	            fact*=i;
	            
	        }
	        System.out.println(fact);
	    }
	}
}
