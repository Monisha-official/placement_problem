// Problem: find minimum and number of strictly greater minimum
// Platform: codechef
// Language: Java
// Verdict: Accepted
// URL: https://www.codechef.com/practice/course/arrays/ARRAYS/problems/OPMIN
// Solved on: 2026-12-20T15:21:55.931Z

class Solution {
    public int countNonMinimum(int[] nums) {
        
            int min=Integer.MAX_VALUE;
            for(int i=0;i<nums.length;i++){
                if(nums[i]<min){
                    min=nums[i];
                }
            }
            int count=0;
            for(int i=0;i<nums.length;i++){
                if(nums[i]>min){
                    count++;
                }
            }
            return count;
        }
}
