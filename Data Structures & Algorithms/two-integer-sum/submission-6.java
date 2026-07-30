class Solution {
    public int[] twoSum(int[] arr, int target) {
        HashMap<Integer,Integer> mpp= new HashMap<>();
        int[] ans=new int[2];
        
        for(int i=0;i<arr.length;i++){
            int more = target-arr[i];
            if(mpp.containsKey(more)){
                ans[0]=mpp.get(more);
                ans[1]=i;
                return ans;
            }
            mpp.put(arr[i],i);
            
        }
        return ans;
        
    }
}
