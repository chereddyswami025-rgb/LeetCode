class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        HashMap<Integer,Integer> map=new HashMap<>();
        int[] res=new int[nums1.length];
        int[] Ng=new int[nums2.length];
        Stack<Integer> st=new Stack<>();
        Arrays.fill(Ng,-1);
        st.push(0);
        for(int i=1;i<nums2.length;i++){
            while(!st.empty()&&nums2[st.peek()]<nums2[i]){
                Ng[st.peek()]=nums2[i];
                st.pop();
            }
            st.push(i);
        }
        for(int i=0;i<nums2.length;i++){
            map.put(nums2[i],Ng[i]);
        }
        for(int i=0;i<nums1.length;i++){
            if(map.containsKey(nums1[i])){
                res[i]=map.get(nums1[i]);
            }
        }

      return res;
        
    }
}