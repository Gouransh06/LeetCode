class Solution {
    public int minimumAverageDifference(int[] nums) {
        long min_avg = Integer.MAX_VALUE;
        long avg1 = 0;
        long avg2 = 0;
        long avg = 0;
        long sum1 = 0;
        long sum2 = 0;
        long count1 = 0;
        int ans = -1;
        long count2 = nums.length;
        for (int i = 0; i < nums.length; i++) {
            sum2 += nums[i];
        }
        for (int i = 0; i < nums.length; i++) {
            count1++;
            count2--;
            sum1 += nums[i];
            sum2 -= nums[i];
            avg1 = sum1 / count1;
            if (count2 == 0) {
                avg2 = 0;
            } else {
                avg2 = sum2 / count2;
            }
            avg = Math.abs(avg1 - avg2);
            if (avg < min_avg) {
                min_avg = avg;
                ans = i;
            }
        }
        return ans;
    }
}