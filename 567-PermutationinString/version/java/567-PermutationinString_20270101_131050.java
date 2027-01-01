// Last updated: 1/1/2027, 1:10:50 PM
1class Solution {
2    public boolean checkInclusion(String s1, String s2) {
3        char a[]=s1.toCharArray();
4        Arrays.sort(a);
5        int k=s1.length();
6        for(int i=0;i<=s2.length()-k;i++){
7            String sub=s2.substring(i,i+k);
8            char b[]=sub.toCharArray();
9            Arrays.sort(b);
10            if(Arrays.equals(a,b)){
11                return true;
12            }
13        }
14        return false;
15    }
16}