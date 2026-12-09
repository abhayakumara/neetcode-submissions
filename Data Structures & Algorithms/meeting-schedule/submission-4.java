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
    public boolean canAttendMeetings(List<Interval> in) {
        in.sort((a, b) -> Integer.compare(a.start, b.start));


        for(int i=1; i<in.size(); i++) {
            Interval first = in.get(i-1);
            if (in.get(i).start < first.end) {
                return false;
            }
        }
        return true;
    }
}
