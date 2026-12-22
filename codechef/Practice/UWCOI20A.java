// Problem: Welcome to the CodeChef AI Tutor
// Platform: codechef
// Language: Java
// Verdict: Accepted
// URL: https://www.codechef.com/practice/course/arrays/ARRAYS/problems/UWCOI20A
// Solved on: 2026-12-22T16:21:48.508Z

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
		    int[] arr=new int[n];
		    for(int i=0;i<n;i++){
		        arr[i]=sc.nextInt();
		        
		    }
		    int max=Integer.MIN_VALUE;
		    for(int i=0;i<n;i++){
		        if(arr[i]>max){
		            max=arr[i];
		        }
		    }
		    System.out.println(max);
		}

	}
}

