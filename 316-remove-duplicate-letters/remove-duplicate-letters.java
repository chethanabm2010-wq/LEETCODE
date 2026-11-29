
class Solution {
    public String removeDuplicateLetters(String s) {

        int[] freq = new int[26];
        boolean[] seen = new boolean[26];

        // Count frequency
        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }

        StringBuilder stack = new StringBuilder();

        for (char c : s.toCharArray()) {

            freq[c - 'a']--;

            if (seen[c - 'a']) {
                continue;
            }

            while (stack.length() > 0 &&
                   stack.charAt(stack.length() - 1) > c &&
                   freq[stack.charAt(stack.length() - 1) - 'a'] > 0) {

                char removed = stack.charAt(stack.length() - 1);

                stack.deleteCharAt(stack.length() - 1);

                seen[removed - 'a'] = false;
            }

            stack.append(c);
            seen[c - 'a'] = true;
        }

        return stack.toString();
    }
}
