class Solution {
    public int maxArea(int[] nums) {
        
        int left = 0;
        int right = nums.length - 1;
        int area = 0;
        int max_area = 0;

        while(left < right){
            if(nums[left] < nums[right]){
                area = nums[left] * (right - left);
                left++;
            }
            else{
                area = nums[right] * (right - left);
                right--;
            }
            max_area = Math.max(max_area, area);
            area = 0;
        }
        return max_area;
    }
}