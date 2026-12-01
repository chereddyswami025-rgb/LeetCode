 
import java.util.Arrays;
class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        HashSet<List<Integer>> set=new HashSet<>();
        Arrays.sort(nums);
        int n=nums.length;
        for(int i=0;i<n;i++){
            int j=i+1;
            int k=n-1;
            while(j<k){
                int sum=nums[i]+nums[j]+nums[k];
            if(sum==0){
                List<Integer> list = Arrays.asList(nums[i],nums[j],nums[k]);
                set.add(list);
                j++;
                k--;

            }
          else if(sum<0)
          {
            j++;
          }
          else if(sum>0 ){
            k--;
          }
        }
        }
         return new ArrayList<>(set);
    }
}