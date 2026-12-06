class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, List<Integer>> graph = new HashMap<>();
        Map<Integer, Integer> in = new HashMap<>();
        Map<Integer, Integer> out = new HashMap<>();

        for (int[] p : pairs) {
            graph.computeIfAbsent(p[0], k -> new ArrayList<>()).add(p[1]);
            out.put(p[0], out.getOrDefault(p[0], 0) + 1);
            in.put(p[1], in.getOrDefault(p[1], 0) + 1);
        }

        int start = pairs[0][0];

        for (int node : out.keySet()) {
            if (out.getOrDefault(node, 0) - in.getOrDefault(node, 0) == 1) {
                start = node;
                break;
            }
        }

        Stack<Integer> stack = new Stack<>();
        List<Integer> path = new ArrayList<>();

        stack.push(start);

        while (!stack.isEmpty()) {
            int node = stack.peek();

            if (graph.containsKey(node) && !graph.get(node).isEmpty()) {
                stack.push(graph.get(node).remove(graph.get(node).size() - 1));
            } else {
                path.add(stack.pop());
            }
        }

        int n = pairs.length;
        int[][] result = new int[n][2];

        for (int i = 0; i < n; i++) {
            result[i][0] = path.get(n - i);
            result[i][1] = path.get(n - i - 1);
        }

        return result;
    }
}