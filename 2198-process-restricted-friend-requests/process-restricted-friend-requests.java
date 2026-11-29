class Solution {
    private int find(int[] parent, int i) {
        if (parent[i] == i)
            return i;
        return parent[i] = find(parent, parent[i]);
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        int[] parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        boolean[] result = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {
            int u = requests[i][0];
            int v = requests[i][1];

            int rootU = find(parent, u);
            int rootV = find(parent, v);

            if (rootU == rootV) {
                result[i] = true;
                continue;
            }

            boolean canUnion = true;
            for (int[] restriction : restrictions) {
                int rx = find(parent, restriction[0]);
                int ry = find(parent, restriction[1]);

                if ((rootU == rx && rootV == ry) || (rootU == ry && rootV == rx)) {
                    canUnion = false;
                    break;
                }
            }

            if (canUnion) {
                parent[rootU] = rootV;
                result[i] = true;
            } else {
                result[i] = false;
            }
        }

        return result;
    }
}