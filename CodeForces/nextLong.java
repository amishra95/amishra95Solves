import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        DataInputStream in = new DataInputStream(new BufferedInputStream(System.in, 1 << 16));
        StringBuilder sb = new StringBuilder();

        int t = (int) nextLong(in);
        while (t-- > 0) {
            int n = (int) nextLong(in);
            long k = nextLong(in);
            int kp = (int) (k & 1);          // parity of k (works for negatives too)

            int aCount = 0;                   // elements of a with parity kp (locked)
            for (int i = 0; i < n; i++) {
                if ((nextLong(in) & 1) == kp) aCount++;
            }
            int bCount = 0;                   // elements of b with parity kp
            for (int i = 0; i < n; i++) {
                if ((nextLong(in) & 1) == kp) bCount++;
            }

            sb.append(aCount <= bCount ? "YES" : "NO").append('\n');
        }
        System.out.print(sb);
    }

    private static long nextLong(DataInputStream in) throws IOException {
        int b = in.read();
        while (b != '-' && (b < '0' || b > '9')) b = in.read();
        boolean neg = false;
        if (b == '-') { neg = true; b = in.read(); }
        long r = 0;
        while (b >= '0' && b <= '9') {
            r = r * 10 + (b - '0');
            b = in.read();
        }
        return neg ? -r : r;
    }
}
