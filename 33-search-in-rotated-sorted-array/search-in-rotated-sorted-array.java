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
            else if(nums[st]<=nums[mid])//left side is sorted
            {
                if(target>=nums[st]&&target<nums[mid])
                    end=mid-1;
                else
                    st=mid+1;
            }
            else//right side is sorted
            {
                if(target>nums[mid]&&target<=nums[end])
                    st=mid+1;
                else
                    end=mid-1;

            }
        }
        return -1;

    }
}

