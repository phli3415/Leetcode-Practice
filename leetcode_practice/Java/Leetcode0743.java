class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        // 1. 建图：graph[u] = {v, w}，节点从 1 开始编号 → 开 n + 1
        List<int[]>[] graph = new List[n + 1];
        for (int i = 1; i <= n; i++) graph[i] = new ArrayList<>();
        for (int[] t : times) graph[t[0]].add(new int[]{t[1], t[2]});

        // 2. 最小堆按距离排序，起点放进去
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));
        pq.offer(new int[]{k, 0});
        boolean[] done = new boolean[n + 1];
        int count = 0, last = 0;

        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            int node = cur[0], d = cur[1];
            if (done[node]) continue;          // 3. 已经确定过 → 这是旧的、更长的记录
            done[node] = true;                 //    第一次出堆 → d 就是最短距离
            count++;
            last = d;
            for (int[] e : graph[node]) {      // 4. 没确定的邻居入堆
                if (!done[e[0]]) pq.offer(new int[]{e[0], d + e[1]});
            }
        }
        return count == n ? last : -1;
    }
}