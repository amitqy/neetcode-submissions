class Solution {
    public int search(int[] arr, int target) {
        int n = arr.length, start = 0, end = n-1;
        while(start <= end)
        {
            int mid = (start + end)/2;
            if(arr[mid] < target)
            {
                start = mid + 1;
            }
            else if(arr[mid] > target)
            {
                end = mid-1;
            }
            else
            {
                return mid;
            }
        }
        return -1;
    }
}
