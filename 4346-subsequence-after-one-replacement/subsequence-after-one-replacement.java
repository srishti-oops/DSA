
class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int a = 0, b = 0, n = s.length();
        for (char c : t.toCharArray()) {
            if (b < n && s.charAt(b) == c) b++;
            b = Math.max(b, a + 1);
            if (a < n && s.charAt(a) == c) a++;
        }
        return b >= n;
    }
}
