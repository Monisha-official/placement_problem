// Problem: i t h i  th   frame is equal to the value of either of its neighbors and remove the  i t h i  th   frame.
// Platform: codechef
// Language: Java
// Verdict: Accepted
// URL: https://www.codechef.com/practice/course/arrays/ARRAYS/problems/COMPRESSVD
// Solved on: 2026-12-20T15:23:48.796Z

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            int n=sc.nextInt();
            int[] arr=new int[n];
            for(int i=0;i<n;i++){
                arr[i]=sc.nextInt();
            }
            int count=1;
            for(int i=1;i<n;i++){
                if(arr[i]!=arr[i-1]){
                    count++;
                }
            }
            System.out.println(count);
        }
        
    }
}