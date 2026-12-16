class Solution {
    public int majorityElement(int[] nums) {
        
        // for(int i=0;i<nums.length;i++){
        //     int cnt=1;
        //     for(int j=i+1;j<nums.length;j++){
        //         if(nums[i]==nums[j]) cnt++;
        //     }
        //     if(cnt>nums.length/2) return nums[i];
        // }
        Arrays.sort(nums);
        return nums[nums.length/2];
    }
}