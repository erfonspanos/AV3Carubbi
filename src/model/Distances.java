package model;

import java.util.HashMap;
import java.util.Map;
import tsp.State;

public class Distances {
    public long[][] dist;
    public Map<State, Long> memo;

    public Distances(int size) {
        dist = new long[size][size];
        memo = new HashMap<>();
    }
}
