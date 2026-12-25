/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

class Solution {
    public int minMeetingRooms(List<Interval> intervals) {
        if (intervals.isEmpty()) {
            return 0;
        }

        intervals.sort(
            (a, b) -> Integer.compare(a.start, b.start)
        );

        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        int ans = 0;

        for (Interval interval : intervals) {

            // Free all rooms that have finished
            while (!minHeap.isEmpty()
                    && minHeap.peek() <= interval.start) {
                minHeap.poll();
            }

            // Occupy a room until this meeting ends
            minHeap.offer(interval.end);
            ans = Math.max(ans, minHeap.size());
        }

        return ans;
    }
}