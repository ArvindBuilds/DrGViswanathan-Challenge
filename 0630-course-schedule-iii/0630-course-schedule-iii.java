
import java.util.*;

class Solution {
    public int scheduleCourse(int[][] courses) {

        // Sort courses by deadline
        Arrays.sort(courses, (a, b) ->
            Integer.compare(a[1], b[1])
        );

        // Max Heap: longest duration at the top
        PriorityQueue<Integer> pq =
            new PriorityQueue<>(Collections.reverseOrder());

        int totalTime = 0;

        for (int[] course : courses) {

            int duration = course[0];
            int deadline = course[1];

            totalTime += duration;
            pq.offer(duration);

            // If deadline is exceeded, remove longest course
            if (totalTime > deadline) {
                totalTime -= pq.poll();
            }
        }

        return pq.size();
    }
}
