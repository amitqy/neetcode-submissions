class Solution {
    public int findMin(int[] nums) {
        int start = 0, n = nums.length, end = n-1, res = nums[0];
        
        while(start <= end)
        {
            // if(nums[start ] < nums[end])
            // {
            //     return Math.min(nums[start], res);
            // }
            int mid = (start+end)/2;
            res = Math.min(nums[mid], Math.min(nums[start],res));

            if(nums[mid] >= nums[start])
            {
                start = mid + 1;
            }
            else
            {
                end = mid - 1;
            }
        }
        return res;
    }
}
