package tsp;
import java.util.*;

public class State {
    public int pos;
    public Set<Integer> remaining;

    public State(int p, Set<Integer> r) {
        this.pos = p;
        this.remaining = r;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof State)) return false;
        State s = (State) o;
        return pos == s.pos && remaining.equals(s.remaining);
    }

    @Override
    public int hashCode() {
        return Objects.hash(pos, remaining);
    }
}
