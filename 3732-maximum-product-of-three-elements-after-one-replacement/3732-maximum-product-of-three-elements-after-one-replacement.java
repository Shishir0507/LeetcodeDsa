class Solution {
    public long maxProduct(int[] nums) {
        long l =0;
        long sl=0;
        for(int i =0;i<nums.length;i++){
            if(Math.abs(nums[i])>Math.abs(l)){
                sl=l;
                l=nums[i];
            }
            else if(Math.abs(nums[i])>Math.abs(sl)){
                sl=nums[i];
            }
        }
        return Math.abs(l*sl)*100000;
    }
}