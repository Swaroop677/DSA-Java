package Graphs;

import java.util.LinkedList;
import java.util.Queue;

// 994. Rotting Oranges
//Medium
public class Orange {
    public int orangesRotting(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        Queue<int[]> queue = new LinkedList<>();
        int fresh = 0;
        // Step 1: Add all initially rotten oranges to queue
        // and count fresh oranges
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == 2) {
                    queue.offer(new int[]{r, c});
                } else if (grid[r][c] == 1) {
                    fresh++;
                }
            }
        }
        // If there are no fresh oranges, answer is 0
        if (fresh == 0) {
            return 0;
        }
        int minutes = 0;
        // 4 directions: up, down, left, right
        int[][] directions = {
            {-1, 0},
            {1, 0},
            {0, -1},
            {0, 1}
        };
        // Step 2: BFS level by level
        while (!queue.isEmpty()) {
            int size = queue.size();
            boolean rottedThisMinute = false;

            for (int i = 0; i < size; i++) {
                int[] current = queue.poll();
                int row = current[0];
                int col = current[1];

                for (int[] dir : directions) {
                    int newRow = row + dir[0];
                    int newCol = col + dir[1];

                    // Check valid cell and fresh orange
                    if (
                        newRow >= 0 && newRow < rows &&
                        newCol >= 0 && newCol < cols &&
                        grid[newRow][newCol] == 1
                    ) {
                        grid[newRow][newCol] = 2;
                        fresh--;
                        queue.offer(new int[]{newRow, newCol});
                        rottedThisMinute = true;
                    }
                }
            }
            // Only count a minute if at least one orange rotted
            if (rottedThisMinute) {
                minutes++;
            }
        }
        // If fresh oranges still remain, impossible
        return fresh == 0 ? minutes : -1;
    }
}
