import java.util.*;
import java.io.*;

public class CTediousProblem {

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;

    static String next() throws IOException {
        while (st == null || !st.hasMoreTokens()) {
            st = new StringTokenizer(br.readLine());
        }
        return st.nextToken();
    }

    static int nextInt() throws IOException { return Integer.parseInt(next()); }
    static long nextLong() throws IOException { return Long.parseLong(next()); }
    static double nextDouble() throws IOException { return Double.parseDouble(next()); }
    static char nextChar() throws IOException { return next().charAt(0); }

    static String nextLine() throws IOException {
        if (st != null && st.hasMoreTokens()) {
            StringBuilder rest = new StringBuilder(st.nextToken());
            while (st.hasMoreTokens()) rest.append(' ').append(st.nextToken());
            return rest.toString();
        }
        return br.readLine();
    }

    static int[] nextIntArray(int n) throws IOException {
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) arr[i] = nextInt();
        return arr;
    }

    static long[] nextLongArray(int n) throws IOException {
        long[] arr = new long[n];
        for (int i = 0; i < n; i++) arr[i] = nextLong();
        return arr;
    }

    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) throws IOException {
        int t = nextInt();
        while (t-- > 0) 
            solve();
        
        System.out.print(sb);
        System.out.flush();
    }

    static void solve() throws IOException {
        int n = nextInt();
        long x = nextLong();
        long[] a = nextLongArray(n);

        char[] res = new char[n];
        long prev = 0;

        for (int i = 0; i < n; i++) {
            long xSame = a[i];
            long xAdd = a[i] + x;
            long xMul = a[i] * x;

            long bestVal = Long.MAX_VALUE;
            char bestOp = '?';

            if (xSame >= prev && xSame < bestVal) {
                bestVal = xSame;
                bestOp = '-';
            }
            if (xAdd >= prev && xAdd < bestVal) {
                bestVal = xAdd;
                bestOp = '+';
            }
            if (xMul >= prev && xMul < bestVal) {
                bestVal = xMul;
                bestOp = '*';
            }

            if (bestOp == '?') {
                sb.append("-1\n");
                return;
            }

            res[i] = bestOp;
            prev = bestVal;
        }

        sb.append(res).append('\n');
    }
}