//Approach 1 Using Binary Search on Ans and Counting O(log^4 * m)
class Solution {
    public int nthUglyNumber(int n) {
        long left=1;
        long right=Integer.MAX_VALUE;
        long result=-1;

        while(left<=right){
            long mid=left+(right-left)/2;

            long count=count(mid);

            if(count>=n){
                result=mid;
                right=mid-1;
            }else{
                left=mid+1;
            }
        }

        return (int)result;
    }

    public long count(long limit){
        int total=0;
        
        for(long a=1;a<=limit;a*=2){
            for(long b=a;b<=limit;b*=3){
                for(long c=b;c<=limit;c*=5){
                    total++;
                }
            }
        }

        return total;
    }
}

//Approach 2 Using Memoisation O(n)
class Solution {
    int p2=0;
    int p3=0;
    int p5=0;
    public int nthUglyNumber(int n) {
        int dp[]=new int[n];
        Arrays.fill(dp,-1);

        return solve(n-1,dp);
    }

    public int solve(int n,int dp[]){
        if(n==0){
            return dp[0]=1;
        }

        if(dp[n]!=-1){
            return dp[n];
        }

        solve(n-1,dp);

        int next2=dp[p2]*2;
        int next3=dp[p3]*3;
        int next5=dp[p5]*5;


        int min=Math.min(next2,Math.min(next3,next5));

        if(min==next2){
            p2++;
        }
        if(min==next3){
            p3++;
        }
        if(min==next5){
            p5++;
        }

        return dp[n]=min;
    }
}

//Approach 3 Tabulation 
class Solution {
    public int nthUglyNumber(int n) {
        int dp[]=new int[n];
        dp[0]=1;
        int p2=0,p3=0,p5=0;

        for(int i=1;i<n;i++){
            int next2=dp[p2]*2;
            int next3=dp[p3]*3;
            int next5=dp[p5]*5;

            int min=Math.min(next2,Math.min(next3,next5));

            if(next2==min){
                p2++;
            }
            if(next3==min){
                p3++;
            }
            if(next5==min){
                p5++;
            }

            dp[i]=min;
        }

        return dp[n-1];
    }
}
