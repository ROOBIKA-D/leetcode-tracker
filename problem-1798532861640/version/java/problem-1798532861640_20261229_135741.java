// Last updated: 12/29/2026, 1:57:41 PM
1class Solution {
2    public int removeDuplicates(int[] nums) {
3        if (nums.length==0){
4            return 0;
5        }
6        else {
7            int k=1;
8            for(int i=1;i<nums.length;i++){
9                if(nums[i]!=nums[k-1]){
10                    nums[k]=nums[i];
11                    k++;
12                }
13            }
14            return k;
15        }
16    }
17}