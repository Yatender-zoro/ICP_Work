package Q4_2653_Sliding_Subarray_Beauty;

public class code {
     public int[] getSubarrayBeauty(int[] nums, int k, int x) {
        int n = nums.length;
        int[] ans = new int[n - k + 1];

        int[] freq = new int[101]; 

        
        for (int i = 0; i < k; i++) {
            freq[nums[i] + 50]++;
        }

        ans[0] = beauty(freq, x);

        
        for (int i = k; i < n; i++) {
            freq[nums[i - k] + 50]--; 
            freq[nums[i] + 50]++;     
            ans[i - k + 1] = beauty(freq, x);
        }

        return ans;
    }

    private int beauty(int[] freq, int x) {
        int cnt = 0;

       
        for (int i = 0; i < 50; i++) {
            cnt += freq[i];
            if (cnt >= x) return i - 50; 
        }
        return 0;
    }
}
