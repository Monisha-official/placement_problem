// Problem: diffi-467
// Platform: codechef
// Contest: 500
// Rating/Difficulty: 500
// Language: Java
// Verdict: Accepted
// URL: https://www.codechef.com/practice/course/basic-programming-concepts/DIFF500/problems/PRACTICEPERF
// Solved on: 2027-01-01T13:26:19.389Z

import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc=new Scanner(System.in);
		int arr[]=new int[4];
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
