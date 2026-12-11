class Solution {
    // boolean flag = true;
    public boolean isPowerOfFour(int n) {
        // if(n<1)
        // flag=false;
        // while(n>1){
        //     if(n%4!=0){
        //         flag=false;
        //         break;
        //     }
        //     else if(n%4==0){
        //         n=n/4;
        //     }
        // }
        // return flag;
        if(n<1)
        return false;
        while(n%4==0){
            n=n/4;
        }
        return n==1;
    }
}