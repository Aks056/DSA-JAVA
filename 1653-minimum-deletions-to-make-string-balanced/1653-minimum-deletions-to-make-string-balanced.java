class Solution {
    public int minimumDeletions(String s) {
        int n = s.length();
        int[] countA = new int[n + 1]; 

        for (int i = n - 1; i >= 0; i--) {
            countA[i] = countA[i + 1] + (s.charAt(i) == 'a' ? 1 : 0);
        }
        
        int minDeletions = Integer.MAX_VALUE;
        int bBefore = 0;
        
        for (int i = 0; i <= n; i++) {
            minDeletions = Math.min(minDeletions, bBefore + countA[i]);
            if (i < n && s.charAt(i) == 'b') {
                bBefore++;
            }
        }
        
        return minDeletions;
    }
}