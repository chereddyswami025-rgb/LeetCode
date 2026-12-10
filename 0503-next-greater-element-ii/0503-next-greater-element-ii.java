class Solution {
    public int[] nextGreaterElements(int[] nums) {
        int n=nums.length;
        int[] out=new int[n];
        Arrays.fill(out,-1);
        Stack<Integer> st=new Stack<>();
        for(int i=2*n-1;i>=0;i--){
            while(!st.empty()&&nums[i%n]>=nums[st.peek()%n]){
                st.pop();
            }
        out[i%n]=st.empty()?-1:nums[st.peek()%n];
        st.push(i);
        
    }
    return out;
}
}