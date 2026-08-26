class Solution {

    public static int calc_hrs(int speed,int[] arr){
        int hrs=0;
        for(int i=0;i<arr.length;i++){
            hrs+=(int) Math.ceil((double)arr[i]/speed);
        }
        return hrs;
    }
    public int minEatingSpeed(int[] arr, int k) {
        Arrays.sort(arr);
        int n=arr.length;
        int l=1;
        int h=arr[n-1];
        int ans=arr[n-1];
        while(l<=h){
            int mid=(l+h)/2; //rate
            
            if(calc_hrs(mid,arr)<=k){ //calculated hrs <= k hrs
                ans=mid;
                h=mid-1;
            } 
            else{
                l=mid+1;
            }
        }
        return ans;
        
    }
}
