
class Solution {
    public boolean possiblyEquals(String s1, String s2) {
        int n = s1.length(), m = s2.length(), offset = 1000;
        Queue<long[]> q = new LinkedList<>();
        Set<Long> visited = new HashSet<>();
        q.offer(new long[]{0, 0, 0});
        while (!q.isEmpty()) {
            long[] cur = q.poll();
            int i = (int) cur[0], j = (int) cur[1], diff = (int) cur[2];
            if (i == n && j == m && diff == 0) return true;
            long key = ((long) i * (m + 1) + j) * 2001 + diff + offset;
            if (!visited.add(key)) continue;
            if (i < n && Character.isDigit(s1.charAt(i))) {
                int num = 0;
                for (int k = i; k < n && k < i + 3 && Character.isDigit(s1.charAt(k)); k++) {
                    num = num * 10 + s1.charAt(k) - '0';
                    q.offer(new long[]{k + 1, j, diff + num});
                }
            }
            if (j < m && Character.isDigit(s2.charAt(j))) {
                int num = 0;
                for (int k = j; k < m && k < j + 3 && Character.isDigit(s2.charAt(k)); k++) {
                    num = num * 10 + s2.charAt(k) - '0';
                    q.offer(new long[]{i, k + 1, diff - num});
                }
            }
            if (diff > 0 && j < m && Character.isLetter(s2.charAt(j))) {
                q.offer(new long[]{i, j + 1, diff - 1});
            } else if (diff < 0 && i < n && Character.isLetter(s1.charAt(i))) {
                q.offer(new long[]{i + 1, j, diff + 1});
            } else if (diff == 0 && i < n && j < m && s1.charAt(i) == s2.charAt(j) && Character.isLetter(s1.charAt(i))) {
                q.offer(new long[]{i + 1, j + 1, 0});
            }
        }
        return false;
    }
}
