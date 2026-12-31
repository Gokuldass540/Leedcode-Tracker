// Last updated: 12/31/2026, 10:04:51 AM
1class Solution {
2    public String reverseStr(String s, int k) {
3        String ans = "";
4
5        for(int i = 0; i < s.length(); i += 2*k) {
6
7            int end = i + k;
8
9            if(end > s.length()) {
10                end = s.length();
11            }
12
13            // Reverse first k characters
14            for(int j = end-1; j >= i; j--) {
15                ans = ans + s.charAt(j);
16            }
17
18            // Add remaining characters normally
19            for(int j = end; j < i+2*k && j < s.length(); j++) {
20                ans = ans + s.charAt(j);
21            }
22        }
23
24        return ans;
25    }
26}