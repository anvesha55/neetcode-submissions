class Solution {
    public List<List<Integer>> threeSum(int[] arr) {
        Arrays.sort(arr);
		int n = arr.length;
		List<List<Integer>> ans = new ArrayList<>();
		for (int i = 0; i<n; i++) {
			if (i>0 && arr[i] == arr[i - 1]) {
				continue;
			}
			
            int l = i + 1;
            int r = n - 1;
            while (l<r) {
                int s = arr[i]+arr[l]+arr[r];
                if (s == 0) {
                    List<Integer> temp = new ArrayList<>();
                    temp.add(arr[i]);
                    
                    temp.add(arr[l]);
                    temp.add(arr[r]);
                    ans.add(temp);
                    l++;
                    r--;
                    while(l<r && arr[l]==arr[l-1]) l++;
                    while(l<r && arr[r]==arr[r+1]) r--;
                    
                    
                }
                else if(s< 0){
                    l++;
                }
                else{
                    r--;
                }
            }
			
		}
		return ans;
        
    }
}
