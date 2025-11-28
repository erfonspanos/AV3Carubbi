package tsp;
import graph.Edge;
import graph.GraphUtils;
import java.util.*;

public class TSPSolver {
    static final long INF = Long.MAX_VALUE / 4;

    List<Edge>[] adj;
    int[] stores;
    long[][] dist;
    Map<State, Long> memo;

    public TSPSolver(List<Edge>[] adj, int[] stores) {
        this.adj = adj;
        this.stores = stores;
        precomputeDistances();
    }

    private void precomputeDistances() {
        int K = stores.length + 1;

        dist = new long[K][K];

        int[] verts = new int[K];
        verts[0] = 0;
        for (int i = 0; i < stores.length; i++)
            verts[i + 1] = stores[i];

        for (int i = 0; i < K; i++) {
            long[] arr = GraphUtils.dijkstra(adj.length, adj, verts[i]);
            for (int j = 0; j < K; j++)
                dist[i][j] = arr[verts[j]];
        }
    }

    private long tsp(int pos, Set<Integer> rem) {
        if (rem.isEmpty())
            return dist[pos][0];

        State st = new State(pos, new HashSet<>(rem));
        if (memo.containsKey(st))
            return memo.get(st);

        long best = INF;
        for (int nxt : rem) {
            Set<Integer> newSet = new HashSet<>(rem);
            newSet.remove(nxt);

            long cand = dist[pos][nxt] + tsp(nxt, newSet);
            best = Math.min(best, cand);
        }

        memo.put(st, best);
        return best;
    }

    public long solve() {
        memo = new HashMap<>();

        int K = stores.length + 1;

        Set<Integer> rem = new HashSet<>();
        for (int i = 1; i < K; i++)
            rem.add(i);

        return tsp(0, rem);
    }
}
