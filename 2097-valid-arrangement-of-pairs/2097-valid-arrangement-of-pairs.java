class Solution {

    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> graph = new HashMap<>();
        Map<Integer, Integer> degree = new HashMap<>();

        for (int[] p : pairs) {
            int u = p[0];
            int v = p[1];

            graph.computeIfAbsent(u, k -> new ArrayDeque<>()).add(v);

            degree.put(u, degree.getOrDefault(u, 0) + 1);
            degree.put(v, degree.getOrDefault(v, 0) - 1);
        }

        int start = pairs[0][0];

        for (int node : degree.keySet()) {
            if (degree.get(node) == 1) {
                start = node;
                break;
            }
        }

        Deque<Integer> stack = new ArrayDeque<>();
        List<int[]> result = new ArrayList<>();

        stack.push(start);

        while (!stack.isEmpty()) {
            int node = stack.peek();

            if (graph.containsKey(node) && !graph.get(node).isEmpty()) {
                int next = graph.get(node).removeLast();
                stack.push(next);
            } else {
                int last = stack.pop();

                if (!stack.isEmpty()) {
                    result.add(new int[] { stack.peek(), last });
                }
            }
        }

        int[][] answer = new int[pairs.length][2];

        for (int i = 0; i < pairs.length; i++) {
            answer[i] = result.get(pairs.length - 1 - i);
        }

        return answer;
    }
}
