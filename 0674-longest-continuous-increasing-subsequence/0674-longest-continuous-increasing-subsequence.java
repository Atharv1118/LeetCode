class Solution {
    public int findLengthOfLCIS(int[] nums) {

        int seq = 1;
        int maxseq = 1;
        for(int i=1; i<nums.length; i++){
            
            if(nums[i] > nums[i-1]){
                seq++;
            }else{
                seq = 1;
            }
          maxseq = Math.max(maxseq , seq);
     }
    return maxseq;
    }
}