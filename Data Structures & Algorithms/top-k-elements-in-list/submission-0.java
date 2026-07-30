

class pair{
    int key;
    int val;
    pair(int key, int val){
        this.key=key;
        this.val=val;
    }
}
class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        PriorityQueue<pair> q= new PriorityQueue<>((a, b) -> (a.key == b.key) ? a.val - b.val : a.key - b.key);
        HashMap<Integer,Integer> mpp= new HashMap<>();
        for(int i=0;i<nums.length;i++){
            mpp.put(nums[i], mpp.getOrDefault(nums[i], 0) + 1);

        }
        for(Map.Entry<Integer, Integer> entry : mpp.entrySet()){
            int x= entry.getKey();
            int y= entry.getValue();
            q.offer(new pair(y,x));
            if(q.size()>k){
                q.poll();
            }
        }
        int[] arr = new int[k];
        for(int i = k - 1; i >= 0; i--){
            arr[i] = q.poll().val;
        }
        return arr;

            
        
        
    }
}
