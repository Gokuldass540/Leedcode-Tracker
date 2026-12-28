// Last updated: 12/28/2026, 2:23:35 PM
1class Solution {
2    public int arraySign(int[] nums) {
3        int sign=1;
4        for(int i:nums){
5            if(i==0){
6                return 0;
7            }
8            if(i<0){
9                sign=-sign;
10            }
11        }
12        return sign;
13    }
14}