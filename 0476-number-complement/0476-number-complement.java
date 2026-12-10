class Solution {
    public int findComplement(int num) {
        
        int ans = 0;
        int pos = 0;
        
        while(num != 0){

            int bit = num & 1;
            bit = bit ^ 1; // for flipping

            ans = ans | (bit << pos); // for placing at correct position
            pos++;

            num = num >> 1;

        }
        return ans;
    }
}