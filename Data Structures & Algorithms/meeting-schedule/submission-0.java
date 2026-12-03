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
        Collections.sort(in, (a, b) -> Integer.compare(a.start, b.start));

        for(int i=1; i<in.size(); i++) {
            Interval one = in.get(i-1);
            Interval sec = in.get(i);

            if(one.end > sec.start) {
                return false;
            }
        }
        return true;
    }
}
