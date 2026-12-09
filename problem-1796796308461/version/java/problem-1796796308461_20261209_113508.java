// Last updated: 09/12/2026, 11:35:08
1class Solution {
2    public int missingNumber(int[] nums) {
3        int n = nums.length;
4       int tot=0;
5       int sum=0;
6       for(int i=0;i<n;i++){
7             sum=sum+nums[i];
8                    }
9                    tot=n*(n+1)/2;
10                    return (tot-sum);
11    }
12}