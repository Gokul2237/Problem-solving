class Solution {
    int sum=0;
    public int addDigits(int num) {
        if(num<=0)
        return 0;
        while(num>9){
        while(num>0){
            int digit=num%10;
            sum=sum+digit;
            num/=10;
        }
        num=sum;
        sum=0;
        }
        return num;
    }
}