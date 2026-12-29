class Solution {
    public int equalSubstring(String s, String t, int maxCost) {
        
        int max = 0;
        int sum = 0;
        int low = 0;
        int high = 0;
        while(high < s.length()){

            sum += Math.abs(s.charAt(high) - t.charAt(high));

            while(sum > maxCost){
                sum -= Math.abs(s.charAt(low) - t.charAt(low));
                low++;
            }
            max = Math.max(max , high - low + 1);
            high++;
        }
    return max;
    }
}