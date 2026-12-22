// Problem: Welcome to the CodeChef AI Tutor
// Platform: codechef
// Language: Java
// Verdict: Accepted
// URL: https://www.codechef.com/practice/course/basic-programming-concepts/DIFF500/problems/PRACTICEPERF
// Solved on: 2026-12-22T16:20:05.697Z

import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc=new Scanner(System.in);
		int[] arr=new int[4];
		int count=0;
		for(int i=0;i<4;i++){
		    arr[i]=sc.nextInt();
		    if(arr[i]>=10){
		        count++;
		    }
		    
		}
		System.out.println(count);

	}
}
