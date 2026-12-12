class Solution {
    public boolean checkPerfectNumber(int num) {
        int sum=0;
        for(int n=1;n<num;n++){
            if(num%n==0){
                sum+=n;
            }
        }
        if(sum==num){
            return true;
        }
        else return false;
    }
}