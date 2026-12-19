class Solution {
    public int arrangeCoins(int target) {
           long st;
        long end;
        st=0;
        end=target;
        while(st<=end)
        {
            long mid=(st+end)/2;
            long coins_used=(mid*(mid+1))/2;
            if(coins_used==target) 
                return (int)mid;
            else if(target>coins_used)
                st=mid+1;
            else
                end=mid-1;
        }
        return (int)end;
    
    }
}
