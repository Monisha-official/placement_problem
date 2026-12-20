// Problem: Welcome to the CodeChef AI Tutor
// Platform: codechef
// Language: Java
// Verdict: Accepted
// URL: https://www.codechef.com/practice/course/arrays/ARRAYS/problems/LARGESECOND
// Solved on: 2026-12-20T12:03:57.554Z

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();

        while (t-- > 0) {
            int n = scanner.nextInt();
            int[] a = new int[n];

            for (int i = 0; i < n; i++) {
                a[i] = scanner.nextInt();
            }
            int largest=Integer.MIN_VALUE;
            int second=Integer.MAX_VALUE;
            for(int i=0;i<n;i++){
                if(a[i]>largest){
                    second=largest;
                    largest=a[i];
                }
                else if(a[i]>second && a[i]!=largest){
                    second=a[i];
                }
            }
           
            System.out.println(largest+second);
            
            
        }
    }
}
