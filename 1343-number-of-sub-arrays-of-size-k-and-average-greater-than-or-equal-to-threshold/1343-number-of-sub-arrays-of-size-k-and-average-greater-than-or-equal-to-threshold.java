class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        
        int res = 0;
        int low = 0;
        int high = k - 1;
        int cnt = 0;
        
        for(int i=low; i<=high; i++){
            res += arr[i];
        }
         if((res / k) >= threshold ) cnt++;

        low = 1;
        high = k;

        while(high < arr.length){

            res = res - arr[low - 1];
            res = res + arr[high];
            if((res / k) >= threshold ) cnt++;
            
            low++;
            high++;
        }  
    
    return cnt;
    }
}