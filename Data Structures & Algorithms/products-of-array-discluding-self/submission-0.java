class Solution {
    public int[] productExceptSelf(int[] nums) {
        
        int n=nums.length;
        int[] ans=new int[n];
        int[] lp=new int[nums.length];
        int[] rp=new int[n];
        int left=1;
        int right=1;
        for(int i=0;i<n;i++){
            lp[i]=left;
            left=left*nums[i];

        }
        for(int i=n-1;i>=0;i--){
            rp[i]=right;
            right=right*nums[i];
        }
        for(int i=0;i<n;i++){
            ans[i]=lp[i]*rp[i];
        }
        return ans;

        
    }
}  
