class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        
        int low = 0;
        int res = 0;
        int len = Integer.MAX_VALUE;

        for(int high =0; high < nums.length; high++){

            res += nums[high];

            while(res >= target){

                len = Math.min(len , (high - low )+1);
                res -= nums[low];
                low++;

            }
           
        }
    return len == Integer.MAX_VALUE ? 0 : len ;
    }
}