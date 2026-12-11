class Solution {
    boolean flag= true;
    public boolean isPowerOfTwo(int n) {
        if(n<=0)
        flag=false;
        while(n>1){
          
            if(n%2!=0){
            flag=false;
            break;
            }
            else if(n%2==0){
                n=n/2;
            }
        }
        return flag;
    }
}