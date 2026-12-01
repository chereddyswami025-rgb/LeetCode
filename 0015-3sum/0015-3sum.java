class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        HashSet<List<Integer>> set=new HashSet<>();
        int n=nums.length;
        for(int i=0;i<n-1;i++){
            HashSet<Integer> ele=new HashSet<>();

            for(int j=i+1;j<n;j++){
                int k=-(nums[i]+nums[j]);
                if(ele.contains(k)){
               List<Integer> list = Arrays.asList(nums[i], nums[j], k);
                  Collections.sort(list);

                set.add(list);
                }
                ele.add(nums[j]);
            }
        }
    return new ArrayList<>(set);
        
    }
}