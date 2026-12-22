
class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];

        // Count frequencies
        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        // Count distinct characters
        int distinct = 0;
        for (int f : freq) {
            if (f > 0) {
                distinct++;
            }
        }

        // No deletion required
        if (distinct <= k) {
            return 0;
        }

        // Sort frequencies
        Arrays.sort(freq);

        int deletions = 0;
        int remove = distinct - k;

        // Remove characters with minimum frequencies
        for (int f : freq) {
            if (f > 0 && remove > 0) {
                deletions += f;
                remove--;
            }
        }

        return deletions;
    }
}
