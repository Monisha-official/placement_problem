// Problem: VALIDANAGRAM
// Platform: codechef
// Language: Java​
// Verdict: Accepted
// URL: https://www.codechef.com/practice/course/strings/STRINGS/problems/VALIDANAGRAM?tab=statement
// Solved on: 2026-12-24T03:48:50.906Z

public static boolean isAnagram(String s, String t) {
    if(s.length()!=t.length()){
        return false;
    }
    char a[]=s.toCharArray();
    char b[]=t.toCharArray();
    Arrays.sort(a);
    Arrays.sort(b);
    return Arrays.equals(a,b);
}