// Problem: , the students should not solve a problem with difficulty  d 1 d  1 ​  , and then later a problem with difficulty  d 2 d  2 ​  , where  d 1 > d 2 d  1 ​  >d  2 ​  .
// Platform: codechef
// Language: Java
// Verdict: Accepted
// URL: https://www.codechef.com/practice/course/arrays/ARRAYS/problems/RATINGINPRAC
// Solved on: 2026-12-20T15:25:18.200Z

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();

        for(int k=0;k<t;k++){
            int n = scanner.nextInt();
            int[] d = new int[n];
            
            for (int i = 0; i < n; i++) {
                d[i] = scanner.nextInt();
            }
            boolean issorted=true;
            for(int i=1;i<n;i++){
                if(d[i]<d[i-1]){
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

