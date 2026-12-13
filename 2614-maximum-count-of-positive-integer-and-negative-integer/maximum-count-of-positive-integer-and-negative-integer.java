class Solution {
    public int maximumCount(int[] nums) {
        int pos_cnt=0;
        int neg_cnt=0;
        int max=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]>0) 
                pos_cnt++;
            else if(nums[i]<0) 
                neg_cnt++;
        }
        if(pos_cnt>=neg_cnt) 
            max=pos_cnt;
        else 
            max=neg_cnt;

        return max;
    }
}