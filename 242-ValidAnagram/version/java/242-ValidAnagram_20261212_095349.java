// Last updated: 12/12/2026, 09:53:49
1class Solution {
2    public boolean isAnagram(String s, String t) {
3        if(s.length()!=t.length()){
4            return false;
5        }
6        int arr[]=new int[256];
7        for(int i=0;i<s.length();i++){
8            arr[s.charAt(i)-'a']++;
9            arr[t.charAt(i)-'a']--;
10        }
11        for(int i=0;i<arr.length;i++){
12            if(arr[i]!=0){
13                return false;
14            }
15        }
16        return true;
17    }
18}