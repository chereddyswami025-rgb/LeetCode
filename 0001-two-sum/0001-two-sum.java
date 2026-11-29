class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer> map=new HashMap<>();
        int left=0,right=nums.length-1;
        int[] arr=new int[2];
        for(int i=0;i<nums.length;i++){
            int k=target-nums[i];
            if(map.containsKey(k)){
               int ex_val=map.get(k);
               arr[0]=ex_val;
               arr[1]=i;
               break;

            }
            else{
                map.put(nums[i],i);
            }
        }
         
      return arr;
    }
}