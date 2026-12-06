class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> graph = new HashMap<>();
        Map<Integer, Integer> degree = new HashMap<>();

        for (int[] p : pairs) {
            graph.computeIfAbsent(p[0], k -> new ArrayDeque<>()).add(p[1]);

            degree.put(p[0], degree.getOrDefault(p[0], 0) + 1);
            degree.put(p[1], degree.getOrDefault(p[1], 0) - 1);
        }

        int start = pairs[0][0];

        for (int node : degree.keySet()) {
            if (degree.get(node) == 1) {
                start = node;
                break;
            }
        }

        Deque<Integer> stack = new ArrayDeque<>();
        List<Integer> path = new ArrayList<>();

        stack.push(start);

        while (!stack.isEmpty()) {
            int node = stack.peek();

            Deque<Integer> neighbors = graph.get(node);

            if (neighbors != null && !neighbors.isEmpty()) {
                stack.push(neighbors.pollLast());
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