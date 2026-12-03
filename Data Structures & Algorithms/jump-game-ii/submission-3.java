class Solution {
    public int jump(int[] nums) {
        if(nums.length == 1) return 0;
        int count = 0;
        int curReach = 0;
        int maxReach = 0;
        for(int i=0;i<nums.length-1;i++){
            maxReach = Math.max(maxReach, nums[i]+i);

            if(i==curReach){
                count++;
                curReach = maxReach;
            }
            if(curReach>=nums.length-1)break;
        }
        return count;
    }
}
