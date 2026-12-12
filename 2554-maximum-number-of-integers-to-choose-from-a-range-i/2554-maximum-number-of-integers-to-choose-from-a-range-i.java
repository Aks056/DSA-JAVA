class Solution {
    public int maxCount(int[] banned, int n, int maxSum) {
        boolean[] isBanned = new boolean[n + 1];
        for (int num : banned) {
            if (num <= n) {
                isBanned[num] = true;
            }
        }

        int count = 0;
        long currentSum = 0;

        for (int i = 1; i <= n; i++) {
            if (isBanned[i]) {
                continue;
            }
            if (currentSum + i > maxSum) {
                break;
            }
            currentSum += i;
            count++;
        }

        return count;
    }
}