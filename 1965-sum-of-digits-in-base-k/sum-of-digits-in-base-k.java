class Solution {
    public int sumBase(int n, int k) {
        int sum=0;
        int place=1;
        if(k!=10){
        while(n>0){
            int digit=n%k;
            sum=sum+(digit*place);
            place*=10;
            n/=k;
        }
        }
        else if(k==10){
            sum=n;
        }
        int res=0;
        while(sum>0){
            int dig=sum%10;
            res+=dig;
            sum/=10;
        }
        return res;
    }
}