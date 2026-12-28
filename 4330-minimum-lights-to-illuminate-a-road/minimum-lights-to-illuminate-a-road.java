class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                diff[Math.max(0, i - lights[i])]++;
                diff[Math.min(n, i + lights[i] + 1)]--;
            }
        }
        int active = 0, ans = 0, covered = -1;
        for (int i = 0; i < n; i++) {
            active += diff[i];
            if (active == 0 && i > covered) {
                ans++;
                covered = i + 2;
            }
        }
        return ans;
    }
}