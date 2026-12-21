class Solution {
    public int findClosest(int x, int y, int z) {
        int num1=Math.abs(x-z);
        int num2=Math.abs(y-z);
        if(num1==num2) return 0;
        else if(num1<num2) return 1;
        else return 2;
    }
}