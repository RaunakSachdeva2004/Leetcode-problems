
class Solution {
    public long subArrayRanges(int[] nums) {
        return sumMax(nums) - sumMin(nums);
    }

    private long sumMax(int[] nums) {
        int n = nums.length;
        long sum = 0;
        Stack<Integer> st = new Stack<>();

        for (int i = 0; i <= n; i++) {
            while (!st.isEmpty() &&
                   (i == n || nums[st.peek()] < nums[i])) {

                int mid = st.pop();
                int left = st.isEmpty() ? -1 : st.peek();

                long count = (long)(mid - left) * (i - mid);
                sum += count * nums[mid];
            }

            st.push(i);
        }

        return sum;
    }

    private long sumMin(int[] nums) {
        int n = nums.length;
        long sum = 0;
        Stack<Integer> st = new Stack<>();

        for (int i = 0; i <= n; i++) {
            while (!st.isEmpty() &&
                   (i == n || nums[st.peek()] > nums[i])) {

                int mid = st.pop();
                int left = st.isEmpty() ? -1 : st.peek();

                long count = (long)(mid - left) * (i - mid);
                sum += count * nums[mid];
            }

            st.push(i);
        }

        return sum;
    }
}
