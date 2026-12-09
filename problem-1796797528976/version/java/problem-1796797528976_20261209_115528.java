// Last updated: 09/12/2026, 11:55:28
1class Solution {
2    public void merge(int[] nums1, int m, int[] nums2, int n) {
3        int arr[]=new int[m+n];
4        for(int i=0;i<m;i++)
5            arr[i]=nums1[i];
6        for(int j=0;j<n;j++)
7        arr[m+j]=nums2[j];
8        Arrays.sort(arr);
9        for(int i=0;i<m+n;i++){
10            nums1[i]=arr[i];
11        }
12    }
13}