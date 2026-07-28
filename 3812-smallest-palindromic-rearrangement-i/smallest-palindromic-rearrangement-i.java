class Solution {
    public String smallestPalindrome(String s) {
        int[] count = new int[26];
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            count[s.charAt(i) - 'a']++;
        }

        int center = 27;

        // 앞부분
        for (int i = 0; i < 26; i++) {
            int a = count[i] / 2;

            if (count[i] % 2 == 1) {
                center = i;
            }

            while (a > 0) {
                result.append((char)(i + 'a'));
                a--;
            }
        }

        // 가운데
        if (center < 27) {
            result.append((char)(center + 'a'));
        }

        // 뒷부분
        for (int i = 25; i >= 0; i--) {
            int a = count[i] / 2;

            while (a > 0) {
                result.append((char)(i + 'a'));
                a--;
            }
        }

        return result.toString();
    }
}