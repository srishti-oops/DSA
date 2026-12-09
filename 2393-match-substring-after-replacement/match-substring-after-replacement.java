
class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] map = new boolean[128][128];
        for (char[] p : mappings) map[p[0]][p[1]] = true;
        int n = s.length(), m = sub.length();
        for (int i = 0; i <= n - m; i++) {
            int j = 0;
            while (j < m) {
                char a = sub.charAt(j), b = s.charAt(i + j);
                if (a != b && !map[a][b]) break;
                j++;
            }
            if (j == m) return true;
        }
        return false;
    }
}
