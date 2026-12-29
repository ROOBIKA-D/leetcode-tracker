// Last updated: 12/29/2026, 3:21:23 PM
1class Solution {
2    public int maxArea(int[] height) {
3        int left=0;
4        int right=height.length-1;
5        int max=0;
6        while(left<right){
7            int width=right-left;
8            int h=Math.min(height[left],height[right]);
9            int area=width*h;
10            max= Math.max(max,area);
11            if(height[left]<height[right]){
12                left++;
13            }else{
14                right--;
15            }
16        }
17        return max;
18        
19    }
20
21}