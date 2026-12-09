// Last updated: 09/12/2026, 09:46:26
1class Solution {
2    public int findMaxConsecutiveOnes(int[] nums) {
3        int max=0;
4        int c=0;
5        for(int i=0;i<nums.length;i++){
6            if(nums[i]==1)c++;
7        else{
8           max= Math.max(max,c);
9            c=0;
10        }
11        }
12        return Math.max(c,max);
13    }
14}