class Solution {
    public int jump(int[] nums) {
        int[] dp = new int[nums.length];
        dp[nums.length-1]=0;
        for(int i = nums.length-2;i>=0;i--){
            int min = dp[i+1]+1;
            for(int j = 2; j<=nums[i];j++){
                if(i+j<=nums.length-1){
                    min = Math.min(dp[i+j] + 1, min);
                }
            }
            dp[i] = min;
        }
        return dp[0];
    }
}