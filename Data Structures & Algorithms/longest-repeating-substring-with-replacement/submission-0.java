class Solution {
    public int characterReplacement(String s, int k) {
        int[] freq = new int[26];
        int left = 0;
        int maxFreq = 0;
        int maxLen = 0;
        int n = s.length();

        for (int right = 0; right < n; right++) {
            int idx = s.charAt(right) - 'A';

            if (++freq[idx] > maxFreq) {
                maxFreq = freq[idx];
            }

            while (right - left + 1 - maxFreq > k) {
                freq[s.charAt(left) - 'A']--;
                left++;
            }

            int curLen = right - left + 1;
            if (curLen > maxLen) {
                maxLen = curLen;
            }
        }

        return maxLen;
    }
}
