class Solution {
    public String resultingString(String s) {
        if(s.length() == 0 || s.length() == 1)return s;
        Stack<Character> st = new Stack<>();
        st.push(s.charAt(0));
        int i = 1;
        while(i < s.length()){
            if(st.isEmpty()){
                st.push(s.charAt(i));
                i++;
            }
            else{
                if(st.peek() - s.charAt(i) == 1 || st.peek() - s.charAt(i) == -1 || st.peek() - s.charAt(i) == 25 ||st.peek() - s.charAt(i) == -25 ){
                    st.pop();
                    i++;
                }else{
                    st.push(s.charAt(i));
                    i++;
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        while(!st.isEmpty()){
            sb.append(st.pop());
        }
        sb.reverse();
        return sb.toString();
    }
}