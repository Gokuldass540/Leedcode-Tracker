// Last updated: 1/1/2027, 10:24:41 PM
1class Solution {
2    public long countValidSubstrings(String s) {
3        int a=-1;
4        int b=-1;
5        int c=-1;
6        long count=0;
7        for(int i=0;i<s.length();i++){
8            if(s.charAt(i)=='a'){
9                a=i;
10
11            }
12            else if(s.charAt(i)=='b'){
13                b=a;
14            }
15            else if(s.charAt(i)=='c'){
16                c=b;
17            }
18            count=count+(i-c);
19        }
20        return count;
21    }
22}