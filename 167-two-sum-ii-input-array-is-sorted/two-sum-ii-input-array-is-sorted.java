class Solution {
    public int[] twoSum(int[] n, int target) {
       int st=0;
       int end=n.length-1;
       int [] res= new int[2];
       while(st<end)
       {
        int sum=n[st]+n[end];
        if(sum==target)
        {
            res[0]=st+1;
            res[1]=end+1;
            return res;
        }
        else if(sum<target) st++;
        else end--;
       }
       return res;
    }
}