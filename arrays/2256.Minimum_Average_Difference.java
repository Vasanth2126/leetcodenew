class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long[]pre=new long[n];
        long[]suf=new long[n];
        pre[0]=nums[0];
        suf[n-1]=nums[n-1];
        for(int i=1;i<n;i++)
        {
            pre[i]=pre[i-1]+nums[i];
        }
        for(int i=n-2;i>=0;i--)
        {
            suf[i]=suf[i+1]+nums[i];
        }
        long min=Integer.MAX_VALUE;
        int minind=0;
        for(int i=0;i<n;i++)
        {
            long prv=0,suff=0;
            prv=pre[i]/(i+1);
            if(i!=n-1)
            {
            suff=suf[i+1]/(n-i-1);
            }
            long val=Math.abs(prv-suff);
            if(min>val)
            {
                min=val;
                minind=i;
            }
        }
        return minind;
    }
}
