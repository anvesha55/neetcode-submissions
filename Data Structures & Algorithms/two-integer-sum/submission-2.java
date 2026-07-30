class Solution {
    public int[] twoSum(int[] nums, int target) {
        int[] ans=new int[2];
        //Arrays.sort(nums);
        for(int i=0;i<nums.length;i++){
            int left=target-nums[i];
            for(int j=i+1;j<nums.length;j++){
                if(nums[j]==left){
                    ans[0]=i;
                    ans[1]=j;
                    return ans;
                }
            }
        }
        return ans;
    }

    
}
