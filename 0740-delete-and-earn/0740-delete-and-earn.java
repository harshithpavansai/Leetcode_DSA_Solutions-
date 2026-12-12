class Solution {
    public int deleteAndEarn(int[] nums) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+nums[i]);
        }
        int max = Integer.MIN_VALUE;
        for(int i : nums){
            max = Math.max(max,i);
        }
        int[] dp = new int[max+1];
        dp[0] = 0;
        dp[1] = map.getOrDefault(1,0);
        for(int i=2;i<=max;i++){
            dp[i] = Math.max(dp[i-1],map.getOrDefault(i,0)+dp[i-2]);
        }
        return dp[max];
    }
}