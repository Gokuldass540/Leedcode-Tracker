// Last updated: 12/28/2026, 9:33:14 PM
1class Solution {
2    public int maxProduct(int[] nums) {
3        Arrays.sort(nums);
4        int a=nums[nums.length-1];
5        int b=nums[nums.length-2];
6        int gokul=(a-1)*(b-1);
7        return gokul;
8    }
9}