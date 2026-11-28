
import java.util.*;

class Solution {
    public int leastInterval(char[] tasks, int n) {

        int[] freq = new int[26];

        for (char task : tasks) {
            freq[task - 'A']++;
        }

        PriorityQueue<Integer> pq =
            new PriorityQueue<>(Collections.reverseOrder());

        for (int count : freq) {
            if (count > 0) {
                pq.offer(count);
            }
        }

        int intervals = 0;

        while (!pq.isEmpty()) {

            List<Integer> temp = new ArrayList<>();
            int executed = 0;

            for (int i = 0; i <= n && !pq.isEmpty(); i++) {

                int count = pq.poll();
                count--;
                executed++;

                if (count > 0) {
                    temp.add(count);
                }
            }

            for (int count : temp) {
                pq.offer(count);
            }

            intervals += pq.isEmpty() ? executed : n + 1;
        }

        return intervals;
    }
}
