class Solution {
    public boolean canPartition(int[] nums) {
        int target=0;
        int sum=0;
        for(int i: nums)
        {
            sum+=i;
        }
        if(sum%2!=0)
        {
            return false;
        }
        target=sum/2;
        boolean dp[][]=new boolean[nums.length+1][target+1];
        for(int i=0;i<=nums.length;i++)
        {
            dp[i][0]=true;

        }
        for(int i=nums.length-1;i>=0;i--)
        {
            for(int j=0;j<=target;j++)
            {
                boolean skip=dp[i+1][j];
                boolean take=false;
                if(nums[i]<=j)
                {
                    take=dp[i+1][j-nums[i]];
                }
                dp[i][j]=skip||take;
            }
        }
        return dp[0][target]; 
        
    }
}
