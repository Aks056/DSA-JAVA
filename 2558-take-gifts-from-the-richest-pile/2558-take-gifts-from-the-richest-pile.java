class Solution {
    public long pickGifts(int[] gifts, int k) {
        int n = gifts.length;
        for (int i = 0; i < k; i++) {
            int maxIdx = 0;
            for (int j = 1; j < n; j++) {
                if (gifts[j] > gifts[maxIdx]) {
                    maxIdx = j;
                }
            }
            if (gifts[maxIdx] == 1) break;
            gifts[maxIdx] = (int) Math.sqrt(gifts[maxIdx]);
        }

        long total = 0;
        for (int g : gifts) {
            total += g;
        }
        return total;
    }
}