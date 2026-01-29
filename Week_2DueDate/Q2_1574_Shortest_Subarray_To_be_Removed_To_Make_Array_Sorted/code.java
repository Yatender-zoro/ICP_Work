package Q2_1574_Shortest_Subarray_To_be_Removed_To_Make_Array_Sorted;

public class code {
    public int findLengthOfShortestSubarray(int[] arr) {
        int n = arr.length;
        int r = n - 1;
        while (r > 0 && arr[r - 1] <= arr[r]) r--;

        if (r == 0) return 0;

        int ans = r;

        int l = 0;
        while (l < n) {
            if (l > 0 && arr[l - 1] > arr[l]) break;

            while (r < n && arr[l] > arr[r]) r++;

            ans = Math.min(ans, r - l - 1);
            l++;
        }

        return ans;
    }
}
