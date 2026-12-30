// Last updated: 12/30/2026, 4:05:45 PM
1import java.util.Arrays;
2
3class Solution {
4    public int thirdMax(int[] nums) {
5        Arrays.sort(nums);
6        int count = 1;
7
8        for (int i = nums.length - 2; i >= 0; i--) {
9            if (nums[i] != nums[i + 1]) {
10                count++;
11            }
12
13            if (count == 3) {
14                return nums[i];
15            }
16        }
17
18        return nums[nums.length - 1];
19    }
20}