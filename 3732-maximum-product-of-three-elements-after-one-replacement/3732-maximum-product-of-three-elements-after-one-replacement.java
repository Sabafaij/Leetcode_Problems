class Solution {
    public long maxProduct(int[] nums) {
        long firstmax=Long.MIN_VALUE;
        long firstmin=Long.MAX_VALUE;
        long secmax=Long.MIN_VALUE;
        long secmin=Long.MAX_VALUE;
        for(int i=0;i<nums.length;i++){
            if(firstmax<=nums[i]){
                secmax=firstmax;
                firstmax=nums[i];

            }
            else if(secmax<=nums[i]){
                secmax=nums[i];
            }
            if(firstmin>=nums[i]){
                secmin=firstmin;
                firstmin=nums[i];

            }
            else if(secmin>nums[i]){
                secmin=nums[i];
            }
        }
        long mult1=Math.abs(firstmax*secmax);
        long mult2=Math.abs(firstmin*secmin);
        long mult3=Math.abs(firstmax*firstmin);
        long max=Math.max(mult1,Math.max(mult2,mult3));
        return max*100000L;
    }
}