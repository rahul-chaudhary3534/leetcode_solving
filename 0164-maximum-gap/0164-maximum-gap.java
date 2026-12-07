
class Solution {
    public int maximumGap(int[] nums) {
        int n = nums.length;

        if (n < 2) return 0;

        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;

        for (int num : nums) {
            min = Math.min(min, num);
            max = Math.max(max, num);
        }

        if (min == max) return 0;

        int bucketSize = Math.max(1, (max - min) / (n - 1));
        int bucketCount = (max - min) / bucketSize + 1;

        int[] bucketMin = new int[bucketCount];
        int[] bucketMax = new int[bucketCount];
        boolean[] used = new boolean[bucketCount];

        for (int num : nums) {
            int idx = (num - min) / bucketSize;

            bucketMin[idx] = used[idx]
                    ? Math.min(bucketMin[idx], num) : num;

            bucketMax[idx] = used[idx]
                    ? Math.max(bucketMax[idx], num) : num;

            used[idx] = true;
        }

        int ans = 0;
        int prevMax = min;

        for (int i = 0; i < bucketCount; i++) {
            if (!used[i]) continue;

            ans = Math.max(ans, bucketMin[i] - prevMax);
            prevMax = bucketMax[i];
        }

        return ans;
    }
}
