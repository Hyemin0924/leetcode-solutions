class Solution {
    public List<Integer> remainingMethods(int n, int k, int[][] invocations) {

        List<Integer>[] graph = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }

        for (int[] call : invocations) {
            graph[call[0]].add(call[1]);
        }
        Set<Integer> suspicious = new HashSet<>();
        Queue<Integer> queue = new LinkedList<>();

        suspicious.add(k);
        queue.add(k);

        while (!queue.isEmpty()) {
            int cur = queue.poll();

            for (int next : graph[cur]) {
                if (!suspicious.contains(next)) {
                    suspicious.add(next);
                    queue.add(next);
                }
            }
        }

        for (int[] call : invocations) {
            if (!suspicious.contains(call[0]) && suspicious.contains(call[1])) {
                List<Integer> result = new ArrayList<>();
                for (int i = 0; i < n; i++) {
                    result.add(i);
                }

                return result;
            }
        }
        List<Integer> result = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (!suspicious.contains(i)) {
                result.add(i);
            }
        }
        return result;
    }
}