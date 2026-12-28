class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int start = Math.max(0, i - lights[i]);
                int end = Math.min(n - 1, i + lights[i]);
                diff[start]++;
                diff[end + 1]--;
            }
        }
        int addedBulbs = 0;
        int litCount = 0;
        int i = 0;

        while (i < n) {
            litCount += diff[i];
            if (litCount == 0) {
                addedBulbs++;
                if (i + 1 < n) litCount += diff[i + 1];
                if (i + 2 < n) litCount += diff[i + 2];
                i += 3;
            } else {
                i++;
            }
        }
        return addedBulbs;
    }
}