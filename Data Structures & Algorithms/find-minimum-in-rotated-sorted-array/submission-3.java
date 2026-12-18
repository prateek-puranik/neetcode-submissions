class Solution {
    public int findMin(int[] nums) {
        int r=nums.length -1;
        int l=0;
        int res=nums[0];

        while(l<=r)
        {
            if(nums[l]<nums[r])
            {
                res=Math.min(res,nums[l]);
                break;
            }
            int m=(l+r+1)/2;
            res = Math.min(res,nums[m]);
            if(nums[m]<nums[r])
            {
                r=m-1;
            }
            else if (nums[m]>=nums[l])
            {
                l=m+1;
            }
        }
        return res;
    }
}
