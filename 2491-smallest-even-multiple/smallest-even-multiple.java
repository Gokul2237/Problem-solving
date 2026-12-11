class Solution {
    int res;
    public int smallestEvenMultiple(int n) {
        while(n==1){
            return 2;
        }
        for(int num=1;num<=n*n;num++){
            if(num%2==0 && num%n==0){
                res=num;
                break;
            }
        }
        return res;
    }
}