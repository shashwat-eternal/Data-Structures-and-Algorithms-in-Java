class Solution {
    public long countNonDecreasingSubarrays(int[] nums, int k) {
        int n = nums.length;
        java.util.ArrayDeque<Integer> deque = new java.util.ArrayDeque<>();

        long cost = 0;
        long ans = 0;
        int right = n - 1;

        for (int left = n - 1; left >= 0; left--) {
            while (!deque.isEmpty() && nums[deque.peekFirst()] <= nums[left]) {
                int idx = deque.pollFirst();
                int next = deque.isEmpty() ? right + 1 : deque.peekFirst();

                cost += (long) (next - idx) * (nums[left] - nums[idx]);
            }

            deque.addFirst(left);

            while (cost > k && right >= left) {
                cost -= (long) nums[deque.peekLast()] - nums[right];

                if (deque.peekLast() == right) {
                    deque.pollLast();
                }

                right--;
            }

            ans += right - left + 1;
        }

        return ans;
    }
}