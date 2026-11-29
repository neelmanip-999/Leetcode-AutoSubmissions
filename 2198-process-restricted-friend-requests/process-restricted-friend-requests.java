class Solution {
    int[] par, sz;
    HashSet<Integer>[] ban;
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        par = new int[n];
        sz = new int[n];
        ban = new HashSet[n];
        for (int i = 0; i < n; i++) {
            par[i] = i;
            sz[i] = 1;
            ban[i] = new HashSet<>();
        }
        for (int[] r : restrictions) {
            ban[r[0]].add(r[1]);
            ban[r[1]].add(r[0]);
        }
        boolean[] ans = new boolean[requests.length];
        for (int i = 0; i < requests.length; i++) {
            int a = find(requests[i][0]);
            int b = find(requests[i][1]);
            if (a == b) {
                ans[i] = true;
                continue;
            }
            if (ban[a].contains(b)) {
                continue;
            }
            if (sz[a] < sz[b]) {
                int t = a;
                a = b;
                b = t;
            }
            par[b] = a;
            sz[a] += sz[b];
            for (int x : ban[b]) {
                ban[x].remove(b);
                ban[x].add(a);
                ban[a].add(x);
            }
            ban[b].clear();
            ans[i] = true;
        }
        return ans;
    }
    private int find(int x) {
        if (par[x] != x) {
            par[x] = find(par[x]);
        }
        return par[x];
    }
}
