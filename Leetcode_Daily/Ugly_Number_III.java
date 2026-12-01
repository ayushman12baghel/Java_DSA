//Approach Using Binary Search O(logm)
class Solution {
    int a;
    int b;
    int c;
    long ab;
    long ac;
    long bc;
    long abc;

    public int nthUglyNumber(int n, int a, int b, int c) {
        this.a=a;
        this.b=b;
        this.c=c;
        this.ab=lcm(1L*a,b);
        this.bc=lcm(1L*b,c);
        this.ac=lcm(1L*a,c);
        this.abc=lcm(1L*ab,c);

        long left=1;
        long right=Integer.MAX_VALUE;
        long result=right;

        while(left<=right){
            long mid=left+(right-left)/2;

            if(count(mid)>=n){
                result=mid;
                right=mid-1;
            }else{
                left=mid+1;
            }
        }

        return (int)result;
    }

    public long lcm(long x,long y){
        return (x/gcd(x,y))*y;
    }

    public long gcd(long x,long y){
        if(y==0){
            return x;
        }

        return gcd(y,x%y);
    }

    public long count(long mid){
        long count=mid/a + mid/b + mid/c;
        count-=mid/ab;
        count-=mid/bc;
        count-=mid/ac;
        count+=mid/abc;

        return count;
    }
}
