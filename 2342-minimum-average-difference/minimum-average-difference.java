class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        if(n==1) return 0;
        long[] sum=new long[n];
        sum[0]=nums[0];
        for(int i=1;i<n;i++){
            sum[i]=sum[i-1]+nums[i];
        }
        long[] avg=new long[n];
        for(int i=0;i<n;i++){
             avg[i]=Math.abs(Math.round(sum[i]/(i+1))-Math.round((sum[n-1]-sum[i])/Math.max(1,(n-i-1))));
        }
        long min=Long.MAX_VALUE;
        for(long i:avg){
            min=Math.min(min,i);
        }
        for(int i=0;i<n;i++){
            if(avg[i]==min) return i;
        }
        return 0;
    }
}