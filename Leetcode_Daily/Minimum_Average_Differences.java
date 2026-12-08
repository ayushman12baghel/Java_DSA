//Approach Using Prefix Sum O(n)
class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;

        long prefix[]=new long[n];
        prefix[0]=nums[0];

        for(int i=1;i<n;i++){
            prefix[i]=prefix[i-1]+nums[i];
        }

        long result=Integer.MAX_VALUE;
        long ans=-1;

        for(int i=0;i<n;i++){
            long first=prefix[i]/(i+1);
            long last=0;
            if(i!=n-1){
                last=(prefix[n-1]-prefix[i])/(n-i-1);
            }

            long diff=Math.abs(first-last);

            if(diff<result){
                result=diff;
                ans=i;
            }
        }

        return (int)ans;
    }
}
