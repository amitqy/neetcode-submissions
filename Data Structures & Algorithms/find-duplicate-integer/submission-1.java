class Solution {
    public int findDuplicate(int[] nums) {
        int n = nums.length;
        int i = 0;
        while(i < n)
        {
            int correctIndex = nums[i]-1;
            if(nums[i] != nums[correctIndex])
            {
                int temp = nums[i];
                nums[i] = nums[correctIndex];
                nums[correctIndex] = temp;
            }
            else
            {
                i++;
            }
        }

        //System.out.println(Arrays.toString(nums));
        i =0;
        while(i < n)
        {
            if(nums[i] != i+1)
            {
                return nums[i];
            }
            i++;
        }
            return -1;

    }
}
