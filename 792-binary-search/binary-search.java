class Solution {
    public int search(int[] nums, int target) {
        int mid;
        int st;
        int end;
        st=0;
        end=nums.length-1;
        while(st<=end)
        {
            mid=(st+end)/2;
            if(nums[mid]==target) 
                return mid;
            else if(target>nums[mid])
                st=mid+1;
            else
                end=mid-1;
        }
       
        return -1;
    }
}
