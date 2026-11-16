
import java.util.Arrays;

public class MergeIntervals {

    public static int[][] merge(int[][] intervals) {

        if (intervals.length <= 1) {
            return intervals;
        }

        // Sort intervals by starting value
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        int[][] result = new int[intervals.length][2];

        int index = 0;

        result[index] = intervals[0];

        for (int i = 1; i < intervals.length; i++) {

            int[] current = intervals[i];
            int[] previous = result[index];

            if (current[0] <= previous[1]) {

                previous[1] = Math.max(previous[1], current[1]);

            } else {

                index++;
                result[index] = current;
            }
        }

        return Arrays.copyOf(result, index + 1);
    }

    public static void main(String[] args) {

        int[][] intervals = {
            {1, 3},
            {2, 6},
            {8, 10},
            {15, 18}
        };

        int[][] result = merge(intervals);

        for (int[] interval : result) {
            System.out.println(
                "[" + interval[0] + ", " + interval[1] + "]"
            );
        }
    }
}
