
public class LongestSubarrayAfterDeletingOneElement {

    public static int longestSubarray(int[] nums) {
        int left = 0;
        int zeros = 0;
        int maxLength = 0;

        for (int right = 0; right < nums.length; right++) {

            if (nums[right] == 0) {
                zeros++;
            }

            while (zeros > 1) {
                if (nums[left] == 0) {
                    zeros--;
                }

                left++;
            }

            int length = right - left + 1;

            // Exactly one element must be deleted
            maxLength = Math.max(maxLength, length - 1);
        }

        return maxLength;
    }

    public static void main(String[] args) {
        int[] nums = {1, 1, 0, 1};

        System.out.println(longestSubarray(nums));
    }
}
