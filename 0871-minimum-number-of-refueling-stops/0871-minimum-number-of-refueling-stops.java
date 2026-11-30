
import java.util.*;

class Solution {
    public int minRefuelStops(int target, int startFuel, int[][] stations) {

        PriorityQueue<Integer> pq =
            new PriorityQueue<>(Collections.reverseOrder());

        long fuel = startFuel;
        int stops = 0;
        int i = 0;

        while (fuel < target) {

            // Add all reachable stations
            while (i < stations.length &&
                   stations[i][0] <= fuel) {

                pq.offer(stations[i][1]);
                i++;
            }

            // No reachable station left
            if (pq.isEmpty()) {
                return -1;
            }

            // Refuel with the maximum available fuel
            fuel += pq.poll();
            stops++;
        }

        return stops;
    }
}
