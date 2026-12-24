class Solution {
    public boolean validDigit(int n, int x) {
        boolean flag=false;
        while(n>9){
            int digit=n%10;
            if(digit==x) {
                flag=true;
            }
            n/=10;
        }
    return flag && (n!=x);
    }
}