class Solution {
    public long maxProduct(int[] nums) {
        long ans = 1;

        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());

        for (int i = 0; i < nums.length; i++) {
            pq.add(Math.abs(nums[i]));
        }

        for (int i = 0; i < 2; i++) {
            ans *= pq.poll();
        }

        return ans * 100000;
    }
}