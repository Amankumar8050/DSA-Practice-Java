class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int low = 0 ; 
        int sum = 0 ; 
        int result = Integer.MAX_VALUE;

        for (int high = 0 ; high < nums.length ; high++) {
            sum += nums[high];
            while(sum >= target){
                int curr_length = high - low + 1;

                result = Math.min(curr_length , result);
                sum = sum - nums[low];
                low++;
            }
        }
        return result == Integer.MAX_VALUE ? 0 : result;
    }
}