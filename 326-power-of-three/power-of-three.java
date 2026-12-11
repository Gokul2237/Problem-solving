class Solution {
    boolean flag=true;
    public boolean isPowerOfThree(int n) {
        if(n<1)
        flag=false;
        while(n>1){
            if(n%3!=0){
            flag=false;
            break;
            }
            else if(n%3==0){
                n=n/3;
            }
        }
        return flag;
    }
}