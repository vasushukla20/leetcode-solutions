class Solution {
    public int jump(int[] nums) {
        //become greedy think you want maximum profit okay 
        // create a dp of nums
        int dp[]=new int[nums.length];
       
        int jumps=0;
        int currentEnd=0;
        int farthest=0;
        for (int i=0;i<nums.length-1;i++){
            farthest=Math.max(farthest,i+nums[i]);
            if (i==currentEnd){
                jumps++;
                currentEnd=farthest;
            }
        }
        return jumps;
    }
}