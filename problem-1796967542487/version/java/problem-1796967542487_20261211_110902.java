// Last updated: 11/12/2026, 11:09:02
1class Solution {
2    public void reverseString(char[] s) {
3        int n=s.length;
4        char co[]=s.clone();
5        for(int i=0;i<n;i++){
6            s[i]=co[n-1-i];
7        }
8    }
9}