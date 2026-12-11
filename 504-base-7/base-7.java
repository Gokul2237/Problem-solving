class Solution {
    public String convertToBase7(int num) {
        int temp=Math.abs(num);
        int place=1;
        int sum=0;
        while(temp>0){
            int digit=temp%7;
            sum=sum+digit*place;
            place*=10;
            temp/=7;
        }
        if(num<0) sum=sum*(-1);
        return Integer.toString(sum);
    }
}