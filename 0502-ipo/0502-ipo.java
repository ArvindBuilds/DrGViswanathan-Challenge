
import java.util.*;

class Solution {
    public int findMaximizedCapital(
        int k, int w, int[] profits, int[] capital
    ) {
        int n = profits.length;

        // Sort projects by required capital
        int[][] projects = new int[n][2];

        for (int i = 0; i < n; i++) {
            projects[i][0] = capital[i];
            projects[i][1] = profits[i];
        }

        Arrays.sort(projects, (a, b) ->
            Integer.compare(a[0], b[0])
        );

        // Max Heap based on profit
        PriorityQueue<Integer> pq =
            new PriorityQueue<>(Collections.reverseOrder());

        int i = 0;

        for (int j = 0; j < k; j++) {

            // Add all affordable projects
            while (i < n && projects[i][0] <= w) {
                pq.offer(projects[i][1]);
                i++;
            }

            // No project is affordable
            if (pq.isEmpty()) {
                break;
            }

            // Choose maximum profit project
            w += pq.poll();
        }

        return w;
    }
}
