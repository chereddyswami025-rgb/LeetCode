class Solution {
    public String removeDuplicates(String s) {
        int n=s.length();
         Stack<Character> st=new Stack<>();
         StringBuilder sb=new StringBuilder();
         st.push(s.charAt(0));
        for(int i=1;i<n;i++){
            char ch=s.charAt(i);
            if(!st.empty()&&ch==st.peek()){
                st.pop();
            }
            else{
                st.push(s.charAt(i));
            } 
            }
            while(!st.empty()){
                sb.append(st.peek());
                st.pop();
            }
          return  sb.reverse().toString();    
    }
}