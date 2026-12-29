// Last updated: 12/29/2026, 2:46:33 PM
1class Solution {
2    public int removeElement(int[] nums, int val) {
3        int n=Integer.MAX_VALUE;
4        int c=0;
5        for(int i=0;i<nums.length;i++){
6            if(nums[i]==val){
7                nums[i]=n;
8            }
9            else{
10                c++;
11            }
12        }
13        Arrays.sort(nums);
14        return c;
15    }
16}