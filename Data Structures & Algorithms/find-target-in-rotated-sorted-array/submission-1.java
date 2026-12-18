class Solution {
    public int search(int[] nums, int target) {
        int l=0;
        int r=nums.length-1;

        while(l<r)
        {
            // System.out.println("Start:"+l+" End:"+r);
            int m=(l+r)/2;
            if(nums[m]==target)
            {
                return m;
            }
            else if(nums[r]>nums[m] && target>nums[m] && target<=nums[r])
            {
                l=m+1;
            }
            else if(nums[m]>nums[l] && target<nums[m] && target>= nums[l])
            {
                r=m-1;
            }
            else if(nums[r]>nums[m])
            {
                r=m-1;
            }
            else if(nums[m]>nums[l])
            {
                // break;

                l=m+1;
            }
        }
        return -1;


    }
}
