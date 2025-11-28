package util;
import java.io.*;

public class FastScanner {
    private final InputStream in;
    private final byte[] buffer = new byte[1 << 16];
    private int ptr = 0, len = 0;

    public FastScanner(InputStream is) { in = is; }

    private int read() throws IOException {
        if (ptr >= len) {
            len = in.read(buffer);
            ptr = 0;
            if (len <= 0) return -1;
        }
        return buffer[ptr++];
    }

    public int nextInt() throws IOException {
        int c;
        while ((c = read()) <= ' ') if (c == -1) return -1;

        int sign = 1;
        if (c == '-') { sign = -1; c = read(); }

        int val = c - '0';
        while ((c = read()) > ' ')
            val = val * 10 + (c - '0');

        return val * sign;
    }
}
