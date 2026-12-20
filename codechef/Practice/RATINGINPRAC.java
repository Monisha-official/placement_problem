// Problem: RATINGINPRAC
// Platform: codechef
// Language: Java​
// Verdict: Accepted
// URL: https://www.codechef.com/practice/course/arrays-new/ARRAYSP01/problems/RATINGINPRAC
// Solved on: 2026-12-20T15:12:51.564Z

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();

        while (t-- > 0) {
            int n = scanner.nextInt();
            int[] d = new int[n];
            
            for (int i = 0; i < n; i++) {
                d[i] = scanner.nextInt();
            }
            boolean issorted=true;
            for(int i=1;i<n;i++){
                if(d[i-1]>d[i]){
                    issorted=false;
                    break;
                }
                
            }
            if(issorted){
                    System.out.println("Yes");
                }
                else{
                    System.out.println("No");
                }
        }
    }
}
