// Problem: search an element in array
// Platform: codechef
// Language: Java
// Verdict: Accepted
// URL: https://www.codechef.com/practice/course/arrays/ARRAYS/problems/SEARCHINARR
// Solved on: 2026-12-20T15:15:41.542Z

public static String solve(int N, int X, int[] A) {
    for(int i=0;i<N;i++){
        if(A[i]==X){
            return "YES";
        }
    }
    return "NO";
}