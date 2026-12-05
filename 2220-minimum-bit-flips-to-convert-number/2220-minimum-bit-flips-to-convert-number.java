class Solution {
    public int minBitFlips(int start, int goal) {
        
        int flips = 0;
        int xor = start ^ goal;

        while(xor > 0){

            if((xor & 1) == 1) flips++;

            xor = xor >> 1;
        }
        return flips;
    }
}