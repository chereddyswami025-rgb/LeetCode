class Solution {
    public  int[] Result(int[] updated,int[] nums,int n)
    {   
        int j,k;
        for(int i=0;i<n;i++)
        {
            j=i-1;
            k=i+1;
                if(j>=0&&nums[i]>nums[j]){
                    updated[i]+=1;
                }
            
                if(k<n&&nums[i]<=nums[k]){
                updated[i]-=1;
                }           
        }  
        return updated;
     } 
    
    public int[] simulateArray(int[] nums, int k) {
        int n=nums.length,j;
        int[] updated=new int[n];
        int[] res=new int[n];
   updated=nums.clone();
        while(k>0){
            res=Result(updated,nums,n);
            nums=res.clone();
            updated=res.clone();
             k--;
        }

        return res;
        
    }
}