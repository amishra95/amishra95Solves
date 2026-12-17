class Solution {
    public int minMoves(int[] nums, int k) {
        int count = 0;
        int[] array = new int[nums.length];

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 1) {
                array[count] = i;
                count++;
            }
        }

        long[] prefixSum = new long[count + 1];
        for (int i = 0; i < count; i++) {
            prefixSum[i + 1] = prefixSum[i] + array[i];
        }

        int left = 0;
        int right = k - 1;
        long best = Long.MAX_VALUE;

        while (right < count) {
            int mid = left + (right - left) / 2;
            long center = array[mid];
            long leftCost = center * (mid - left) - (prefixSum[mid] - prefixSum[left]);
            long rightCost = (prefixSum[right + 1] - prefixSum[mid + 1]) - center * (right - mid);

            best = Math.min(best, leftCost + rightCost);
            left++;
            right++;
        }

        long Le = (k - 1) / 2;
        long Re = k / 2;
        long correction = Le * (Le + 1) / 2 + Re * (Re + 1) / 2;

        return (int) (best - correction);
    }
}
