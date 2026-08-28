class Solution {
    public String lexGreaterPermutation(String s, String target) {
        
        int[] freq = new int[26];

        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        StringBuilder prefix = new StringBuilder();
        String answer = "";

        for (int i = 0; i < target.length(); i++) {
            int targetChar = target.charAt(i) - 'a';

            int nextGreater = -1;
            for (int ch = targetChar + 1; ch < 26; ch++) {
                if (freq[ch] > 0) {
                    nextGreater = ch;
                    break;
                }
            }

            if (nextGreater != -1) {
                freq[nextGreater]--;

                StringBuilder candidate = new StringBuilder(prefix);
                candidate.append((char) ('a' + nextGreater));

                for (int ch = 0; ch < 26; ch++) {
                    for (int count = 0; count < freq[ch]; count++) {
                      candidate.append((char) ('a' + ch));
                    }
                }

                answer = candidate.toString();
                freq[nextGreater]++;
            }

            if (freq[targetChar] == 0) {
                break;
            }

            freq[targetChar]--;
            prefix.append(target.charAt(i));
        }

        return answer;
    }
}