class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        int n=nums.length;
        int maxcnt=0;
       
        for(int i=0;i<n;i++){
            set.add(nums[i]);
        }
        for(int it:set){
            if(!set.contains(it-1)){
                int x=it;
                int cnt=1;
                while(set.contains(x+1)){
                    x=x+1;
                    cnt++;
                }
                maxcnt=Math.max(cnt,maxcnt);
            }
            
        }
        return maxcnt;
        
    }
}
