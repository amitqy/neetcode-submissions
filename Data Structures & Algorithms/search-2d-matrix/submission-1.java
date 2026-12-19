class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int n = matrix.length;

        int start = 0, end = n-1;

        while(start <= end)
        {
            int mid = (start + end)/2;
            if(matrix[mid][0] == target)
            {
                return true;
            }

            else if(matrix[mid][0] < target)
            {
                if(found(matrix[mid], target))
                {
                    return true;
                }
                start = mid + 1;
            }
            else
            {
                end = mid -1;
            }
        }
        return false;

    }

    public boolean found(int[] arr, int target)
    {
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
                return true;
            }
        }
        return false;
    }
}
