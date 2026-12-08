import java.io.*;
import java.util.*;

public class Main {
    static final int MOD = 1_000_000_009;

    static int T;
    static int N;
    static long[] dp;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        T = Integer.parseInt(br.readLine());

        dp = new long[1_000_001];
        dp[1] = 1;
        dp[2] = 2;
        dp[3] = 4;

        for (int i = 4; i < dp.length; ++i) {
            dp[i] = (dp[i - 3] + dp[i - 2] + dp[i - 1]) % MOD;
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < T; ++i) {
            int input = Integer.parseInt(br.readLine());
            sb.append(dp[input]).append('\n');
        }

        System.out.print(sb);
    }
}
