class Solution {
   public int[] maxSlidingWindow(int[] nums, int k) {
        Deque<Integer> list = new LinkedList<>();
        int n = nums.length;
        int[] ans = new int[n - k + 1];
        int start = 0, end = 0, idx=0;
        while (end < n) {
            if (end - start + 1 < k) {
                while (!list.isEmpty() && nums[end] > nums[list.peekLast()]) {
                    list.removeLast();
                }
                list.addLast(end);
            } else {
                while (!list.isEmpty() && nums[end] > nums[list.peekLast()]) {
                    list.removeLast();
                }
                list.addLast(end);
                ans[idx++] = nums[list.getFirst()];
                start++;
                if (start > list.getFirst()) {
                    list.removeFirst();
                }
            }
            end++;
        }
        return ans;
    }
}