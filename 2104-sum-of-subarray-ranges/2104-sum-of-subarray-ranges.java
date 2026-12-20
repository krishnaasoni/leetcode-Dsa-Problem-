class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        int[] neg = new int[n];
        for (int i = 0; i < n; i++) neg[i] = -nums[i];

        // sum of ranges = (sum of subarray maxes) - (sum of subarray mins)
        // sum of mins = -(sum of maxes of the negated array)
        return sumOfMaxes(nums) + sumOfMaxes(neg);
    }

    private long sumOfMaxes(int[] arr) {
        int n = arr.length;
        long res = 0;
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i <= n; i++) {
            while (!stack.isEmpty() && (i == n || arr[stack.peek()] < arr[i])) {
                int j = stack.pop();
                int left = stack.isEmpty() ? -1 : stack.peek();
                res += (long) arr[j] * (j - left) * (i - j);
            }
            stack.push(i);
        }
        return res;
    }
}