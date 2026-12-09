class Solution {
    public List<List<Integer>> subsets(int[] nums) {

       List<List<Integer>> ans = new ArrayList<>();
       int n = nums.length;

       int subset = 1<<nums.length;

       for(int i=0; i<subset ; i++){
            
            ArrayList<Integer> ls = new ArrayList<>();

            for(int j=0; j<nums.length; j++){

              if((i & (1<<j)) != 0 ){
                     ls.add(nums[j]);
              }
            }
            ans.add(ls);
       } 
       return ans;
    }
}