class Solution {
    public int[] arrayChange(int[] nums, int[][] op) {
        // ArrayList<Integer> li = new ArrayList<>();
        // for(int i=0;i<nums.length;i++){
        //     li.add(nums[i]);
        // }
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],i);
        }
        for(int i=0;i<op.length;i++){
            int index = map.get(op[i][0]);
            nums[index] = op[i][1];

            // map.remove(op[i][0]);
            map.put(op[i][1],index);
        }
        // for(int i=0;i<op.length;i++){
        //     if(li.contains(op[i][0])){
        //         li.set(li.indexOf(op[i][0]),op[i][1]);
        //     }
        // }
        // for(int i=0;i<nums.length;i++){
        //     nums[i]=li.get(i);
        // }
        return nums;
    }
}