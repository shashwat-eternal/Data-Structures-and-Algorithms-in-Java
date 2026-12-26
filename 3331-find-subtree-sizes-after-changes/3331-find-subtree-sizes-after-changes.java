class Solution {
    public int[] findSubtreeSizes(int[] parent, String s) {
        int n = parent.length;

        List<Integer>[] tree = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            tree[i] = new ArrayList<>();
        }

        for (int i = 1; i < n; i++) {
            tree[parent[i]].add(i);
        }

        int[] newParent = parent.clone();
        int[] last = new int[26];
        Arrays.fill(last, -1);

        int[] stack = new int[2 * n];
        int[] previous = new int[n];
        int top = 0;

        stack[top++] = 0;

        while (top > 0) {
            int node = stack[--top];

            if (node >= 0) {
                int c = s.charAt(node) - 'a';

                previous[node] = last[c];

                if (last[c] != -1) {
                    newParent[node] = last[c];
                }

                last[c] = node;

                stack[top++] = ~node;

                for (int child : tree[node]) {
                    stack[top++] = child;
                }
            } else {
                node = ~node;
                int c = s.charAt(node) - 'a';
                last[c] = previous[node];
            }
        }

        int[] size = new int[n];
        Arrays.fill(size, 1);

        int[] order = new int[n];
        int count = 0;

        stack = new int[n];
        top = 0;
        stack[top++] = 0;

        while (top > 0) {
            int node = stack[--top];
            order[count++] = node;

            for (int child : tree[node]) {
                stack[top++] = child;
            }
        }

        for (int i = n - 1; i > 0; i--) {
            int node = order[i];
            size[newParent[node]] += size[node];
        }

        return size;
    }
}