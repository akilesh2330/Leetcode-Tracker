// Last updated: 12/29/2026, 9:07:40 AM
1class Solution {
2    public int findMaxConsecutiveOnes(int[] nums) {
3        int count=0;
4        int sum=0;
5        for(int i=0;i<nums.length;i++){
6            if(nums[i]==1){
7                count++;
8            }else{
9                count=0;
10            }
11            sum=Math.max(sum,count);
12        }
13        return sum;
14    }
15}