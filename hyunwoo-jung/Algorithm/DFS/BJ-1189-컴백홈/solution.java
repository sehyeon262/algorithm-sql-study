import java.io.*;
import java.util.*;

public class Main {
    static int R, C, K;
    static char[][] map;

    static int[] dr = {0, 1, 0, -1};
    static int[] dc = {1, 0, -1, 0};

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        R = Integer.parseInt(st.nextToken());
        C = Integer.parseInt(st.nextToken());
        K = Integer.parseInt(st.nextToken());

        map = new char[R][C];
        for (int i = 0; i < R; ++i) {
            String input = br.readLine();

            for (int j = 0; j < C; ++j) {
                map[i][j] = input.charAt(j);
            }
        }

        boolean[][] visited = new boolean[R][C];
        visited[R - 1][0] = true;
        int answer = dfs(R - 1, 0, 1, visited);

        System.out.println(answer);
    }

    private static int dfs(int r, int c, int dist, boolean[][] visited) {
        if (dist > K) return 0;

        if (r == 0 && c == C - 1) {
            return dist == K ? 1 : 0;
        }

        int count = 0;
        for (int d = 0; d < 4; ++d) {
            int nr = r + dr[d];
            int nc = c + dc[d];

            if (nr < 0 || nr >= R || nc < 0 || nc >= C) continue;
            if (visited[nr][nc]) continue;
            if (map[nr][nc] == 'T') continue;

            visited[nr][nc] = true;
            count += dfs(nr, nc, dist + 1, visited);
            visited[nr][nc] = false;
        }

        return count;
    }
}
