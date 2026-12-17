class Solution {
    public int characterReplacement(String s, int k) {
        int left = 0;
        int maxLength = 0;
        int maxFreq = 0;

        int[] freq = new int[26];

        for (int right = 0; right < s.length(); right++) {

            char ch = s.charAt(right);

            freq[ch - 'A']++;

            if (freq[ch - 'A'] > maxFreq) {
                maxFreq = freq[ch - 'A'];
            }

            while ((right - left + 1) - maxFreq > k) {

                char leftChar = s.charAt(left);

                freq[leftChar - 'A']--;

                left++;

                maxFreq = 0;

                for (int i = 0; i < 26; i++) {
                    if (freq[i] > maxFreq) {
                        maxFreq = freq[i];
                    }
                }
            }

            int length = right - left + 1;

            if (length > maxLength) {
                maxLength = length;
            }
        }

        return maxLength;
        
    }
}