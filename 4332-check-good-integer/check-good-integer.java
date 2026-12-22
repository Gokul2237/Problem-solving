class Solution {
    public boolean checkGoodInteger(int n) {
        int sqrsum=0;
        int sum=0;
        int t=n;
        while(n>0){
            int digit=n%10;
            sqrsum+=digit*digit;
            n/=10;
        }
        while(t>0){
            int digit=t%10;
            sum+=digit;
            t/=10;
        }
        if(sqrsum-sum >=50) return true;
        else return false;
    }
}