class Solution {
    public int[] answerQueries(int[] nums, int[] queries) {
        Arrays.sort(nums);
        int m=nums.length;
        int n=queries.length;
        int[] ans=new int[n];
        for(int i=0;i<n;i++){
            int sum=0;
            int curr=0;
            for(int j=0;j<m;j++){
                sum+=nums[j];
                if(sum<=queries[i]){
                    curr=j+1;
                }
                else{
                    break;
                }

            }
            ans[i]=curr;
        }
        return ans;
    }
}