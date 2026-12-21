class Solution {
    public int findLengthOfLCIS(int[] nums) {

            if (nums == null || nums.length == 0) {
            return 0;
        }
        int seq = 1;
        int maxseq = 1;
        for(int i=1; i<nums.length; i++){
            
            if(nums[i] > nums[i-1]){
                seq++;
                
                if(seq > maxseq){
                    maxseq = seq;
                }
            }else{
                seq = 1;
            }
     }
    return maxseq;
    }
}