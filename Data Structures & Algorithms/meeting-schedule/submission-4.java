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
    public boolean canAttendMeetings(List<Interval> intervals) {
        if(intervals.size() == 0){
            return true;
        }
        boolean ans = true;
        Collections.sort(intervals, (a, b) -> Integer.compare(a.start, b.start));

        int currentStart = intervals.get(0).start;
        int currentEnd = intervals.get(0).end;

        for(int i = 1; i < intervals.size(); i++){
            int nextStart = intervals.get(i).start;
            int nextEnd = intervals.get(i).end;

            if(nextStart < currentEnd){
                ans = false;
                // currentEnd = Math.max(currentEnd, nextEnd);
            }else{
                // ans.add(new int[]{currentStart, currentEnd});

                currentStart = nextStart;
                currentEnd = nextEnd;
            }


        }


        return ans;
    }
}
