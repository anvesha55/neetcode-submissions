class Solution {
    public int[] twoSum(int[] arr, int target) {
        int[] ans=new int[2];
        int n=arr.length;
        int l=0;
        int r=n-1;
        while(l<r){
            int s=arr[l]+arr[r];
            if(s==target){
                ans[0]=l+1;
                ans[1]=r+1;
                return ans;
            }
            else if(s<target){
                l++;
            }
            else {
                r--;
            }
        }
        return ans;
        
    }
}
