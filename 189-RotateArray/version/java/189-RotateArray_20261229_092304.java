// Last updated: 12/29/2026, 9:23:04 AM
1
2class Solution {
3
4    public void reverse(int[] nums, int start, int end) {
5
6        while (start < end) {
7
8            int temp = nums[start];
9            nums[start] = nums[end];
10            nums[end] = temp;
11
12            start++;
13            end--;
14        }
15    }
16
17    public void rotate(int[] nums, int k) {
18
19        int n = nums.length;
20        k = k % n;
21
22        reverse(nums, 0, n - 1);
23        reverse(nums, 0, k - 1);
24        reverse(nums, k, n - 1);
25    }
26}
27