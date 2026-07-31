class Solution {
    public int sumOddLengthSubarrays(int[] arr) {
        int k = (arr.length / 2) + 1; 
        int t = 1; 
        int tot = 0; 
        
        for (int i = 0; i < k; i++) {
            int cws = 0;
            for (int j = 0; j < arr.length; j++) {
                cws += arr[j]; 
                if (j >= t) {
                    cws -= arr[j - t];
                }
                
                if (j >= t - 1) {
                    tot += cws;
                }
            }
            t += 2; 
        }
        return tot;
    }
}
