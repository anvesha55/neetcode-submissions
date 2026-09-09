class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int n=nums1.length;
        int m=nums2.length;

        int i=n-1;
        int j=0;
        while(i>=0 && j<m){
            if(nums1[i]>nums2[j]){
                int temp=nums1[i];
                nums1[i]=nums2[j];
                nums2[j]=temp;
                i--;
                j++;
                
            }
            else{
                break; // as both the arrays are sorted in them selves so if at any point we get an element of nums 1 <= nums 2 element means all the rest of the element are in sorted in correspondance to both
            }
            
        }
        Arrays.sort(nums1);
        Arrays.sort(nums2);

        int l=m+n;
        if(l%2!=0){
            int k=(int)l/2;

            if(k<=n-1){
                return nums1[k];
            }
            else{
                return nums2[k-n];
            }
        }
        else{
            int y=(int)l/2;
            if(y-1<n && y<n){
                return (nums1[y-1]+nums1[y])/2.0;
            }
            else if(y-1<n){
                return (nums1[y-1]+nums2[0])/2.0;
            }
            else{
                return (nums2[y-1-n]+nums2[y-n])/2.0;
            }
        }
        
    }
}
