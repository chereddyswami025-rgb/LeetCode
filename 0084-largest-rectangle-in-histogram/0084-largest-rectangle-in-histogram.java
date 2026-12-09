class Solution {
    int[] NSE(int[] heights){
        int[] NS=new int[heights.length];
        Arrays.fill(NS,-1);
        Stack<Integer> st=new Stack<>();
        st.push(0);
        for(int i=1;i<heights.length;i++){
            while(!st.empty()&&heights[i]<heights[st.peek()]){
            NS[st.peek()]=i;
            st.pop();
            }
           st.push(i);
        }
        return NS;
    }

    int[] PSE(int[] heights){
        int[] PS=new int[heights.length];
        int n=heights.length;
        Arrays.fill(PS,-1);
        Stack<Integer> st=new Stack<>();
        st.push(n-1);
        for(int i=n-2;i>=0;i--){
            while(!st.empty()&&heights[i]<heights[st.peek()]){
                PS[st.peek()]=i;
                st.pop();
            }
           st.push(i);
        }
        return PS;
    }





    public int largestRectangleArea(int[] heights) {
        int[] NS=NSE(heights);
        int[] PS=PSE(heights);
        int n=heights.length;
        int largest=Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
           int width=(NS[i]<0?n:NS[i])-PS[i]-1;
           int area=width*heights[i];
            largest=Math.max(largest,area);
        }
        return largest;
    }
}