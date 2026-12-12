
class Solution {
    public long maxProduct(int[] nums) {
        long max = 0;
        long secondMax = 0;

        for(int num : nums) {
            long value = Math.abs((long)num);

            if(value > max) {
                secondMax = max;
                max = value;
            }
            else if(value > secondMax) {
                secondMax = value;
            }
        }

        return max * secondMax * 100000;
    }
}
