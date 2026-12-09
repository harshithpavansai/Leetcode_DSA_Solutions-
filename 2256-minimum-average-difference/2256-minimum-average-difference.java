class Solution {
    public int minimumAverageDifference(int[] prefix) {
        long minindex=0;
        long favg = Long.MAX_VALUE;
        long fin=0;
        long[] nums = new long[prefix.length];

        nums[0] = prefix[0];
        for(int i=1;i<prefix.length;i++){
            nums[i] = prefix[i] + nums[i-1];
            if(i==prefix.length-1){
                fin=nums[i];
            }
        }
        // if(nums.length==1){
        //     return 0;
        // }
        for(int i=0;i<nums.length;i++){
            // try{
            long left = nums[i]/(i+1);
            long right=0;
            if(i!=nums.length-1)
             right = (fin-nums[i])/(nums.length-1-i);
            // }
            long avg = Math.abs(left-right);
            
            if(avg < favg){
                favg = Math.min(avg,favg);
                minindex = i;
            }
        }
        return (int)minindex;
    }
}