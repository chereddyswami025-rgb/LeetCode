class Solution {
    public int maxDistance(int[] nums1, int[] nums2) {
        int n1=nums1.length,n2=nums2.length,max=0;
        int i=0,j=0;
         while(i<n1&&j<n2){
            if(i<=j&&nums1[i]<=nums2[j]){
                max=Math.max(max,j-i);
                j++;
                if(j==n2&&i!=n1-1){
                    i+=1;
                    j+=i;
                }
            }
            else{

                i+=1;
                j=i+1;

            }
         }
        return max;
    }
}