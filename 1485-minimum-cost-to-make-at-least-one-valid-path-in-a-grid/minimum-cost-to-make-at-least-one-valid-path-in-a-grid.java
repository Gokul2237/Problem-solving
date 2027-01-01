class Solution {
    public int minCost(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        int[][] dist = new int[m][n];

        for (int[] row : dist) {
            java.util.Arrays.fill(row, Integer.MAX_VALUE);
        }

        int[] dr = {0, 0, 1, -1};
        int[] dc = {1, -1, 0, 0};

        java.util.Deque<int[]> dq = new java.util.ArrayDeque<>();

        dq.offerFirst(new int[]{0, 0});
        dist[0][0] = 0;

        while (!dq.isEmpty()) {
            int[] curr = dq.pollFirst();

            int r = curr[0];
            int c = curr[1];

            for (int d = 0; d < 4; d++) {
                int nr = r + dr[d];
                int nc = c + dc[d];

                if (nr >= 0 && nr < m && nc >= 0 && nc < n) {

                    int cost = (grid[r][c] == d + 1) ? 0 : 1;

                    if (dist[r][c] + cost < dist[nr][nc]) {

                        dist[nr][nc] = dist[r][c] + cost;

                        if (cost == 0) {
                            dq.offerFirst(new int[]{nr, nc});
                        } else {
                            dq.offerLast(new int[]{nr, nc});
                        }
                    }
                }
            }
        }

        return dist[m - 1][n - 1];
    }
}