package graph;
import java.util.*;

public class GraphUtils {
    static final long INF = Long.MAX_VALUE / 4;

    public static long[] dijkstra(int n, List<Edge>[] adj, int src) {
        long[] dist = new long[n];
        Arrays.fill(dist, INF);
        dist[src] = 0;

        PriorityQueue<long[]> pq =
            new PriorityQueue<>(Comparator.comparingLong(a -> a[0]));

        pq.add(new long[]{0, src});

        while (!pq.isEmpty()) {
            long[] cur = pq.poll();
            long d = cur[0];
            int u = (int)cur[1];

            if (d != dist[u]) continue;

            for (Edge e : adj[u]) {
                long nd = d + e.w;
                if (nd < dist[e.to]) {
                    dist[e.to] = nd;
                    pq.add(new long[]{nd, e.to});
                }
            }
        }

        return dist;
    }
}
