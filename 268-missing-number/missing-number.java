class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length;
        int asum = n*(n+1);
        int r1 = asum/2;
        int sum = 0;
        for(int i=0;i<n;i++){
            sum+=nums[i];

        }
        int mno = r1-sum;
        return mno;
    }
}