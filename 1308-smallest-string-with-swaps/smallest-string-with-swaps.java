class Solution {
    private int[] parent;
    private int find(int x) {
        int root = x;
        while (parent[root] != root) root = parent[root];  
        while (x != root) {                             
            int next = parent[x];
            parent[x] = root;
            x = next;
        }
        return root;
    }
    private void unite(int a, int b) {
        int ra = find(a), rb = find(b);
        parent[ra] = rb;
    }
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }
        for (List<Integer> it : pairs) {
            unite(it.get(0), it.get(1));
        }
        Map<Integer, List<Integer>> groups = new HashMap<>();
        for (int i = 0; i < n; i++) {
            int f = find(i);
            groups.computeIfAbsent(f, k -> new ArrayList<>()).add(i);
        }
        char[] ans = s.toCharArray();
        for (List<Integer> group : groups.values()) {
            List<Integer> idx = new ArrayList<>(group);
            char[] chars = new char[idx.size()];
            for (int k = 0; k < idx.size(); k++) {
                chars[k] = s.charAt(idx.get(k));
            }
            Collections.sort(idx);
            Arrays.sort(chars);
            for (int k = 0; k < idx.size(); k++) {
                ans[idx.get(k)] = chars[k];
            }
        }
        return new String(ans);
    }
}