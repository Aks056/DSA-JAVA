class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int[] ans = new int[nums1.length];

        for (int i = 0; i < nums1.length; i++) {
            int x = nums1[i];
            int j = 0;
            
            while (nums2[j] != x) {
                j++;
            }

            int nextGreater = -1;
            for (int k = j + 1; k < nums2.length; k++) {
                if (nums2[k] > x) {
                    nextGreater = nums2[k];
                    break;
                }
            }

            ans[i] = nextGreater;
        }

        return ans;
    }
}