package graphs;

import java.util.LinkedList;
import java.util.Queue;

public class ValidPath {
    
    // TC: O(A*B*C)
    // SC:(A*B)
    public String solve(int A, int B, int C, int D, int[] E, int[] F) {

        boolean[][] blocked = new boolean[A + 1][B + 1];

        // Mark all blocked cells
        for (int i = 0; i <= A; i++) {
            for (int j = 0; j <= B; j++) {
                for (int k = 0; k < C; k++) {
                    int dx = i - E[k];
                    int dy = j - F[k];

                    if (dx * dx + dy * dy <= D * D) {
                        blocked[i][j] = true;
                        break;
                    }
                }
            }
        }

        // If start or destination is blocked
        if (blocked[0][0] || blocked[A][B]) {
            return "NO";
        }

        boolean[][] visited = new boolean[A + 1][B + 1];

        int[] dx = {-1, -1, -1, 0, 0, 1, 1, 1};
        int[] dy = {-1, 0, 1, -1, 1, -1, 0, 1};

        Queue<int[]> queue = new LinkedList<>();
        queue.offer(new int[]{0, 0});
        visited[0][0] = true;

        while (!queue.isEmpty()) {

            int[] curr = queue.poll();
            int x = curr[0];
            int y = curr[1];

            if (x == A && y == B) {
                return "YES";
            }

            for (int i = 0; i < 8; i++) {

                int nx = x + dx[i];
                int ny = y + dy[i];

                if (nx >= 0 && nx <= A &&
                    ny >= 0 && ny <= B &&
                    !blocked[nx][ny] &&
                    !visited[nx][ny]) {

                    visited[nx][ny] = true;
                    queue.offer(new int[]{nx, ny});
                }
            }
        }

        return "NO";
    }
}
