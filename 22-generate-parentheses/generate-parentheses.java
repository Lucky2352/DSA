class Solution {
    List<String> ans;
    void recursion(int open,int  close,String s,int n){
        if(s.length() == 2*n){
            ans.add(s);
            return;
        }
        if(open < n){
            recursion(open + 1,close,s + "(",n);
        }
        if(close < open){
            recursion(open,close + 1,s + ")",n);
        }
    }
    public List<String> generateParenthesis(int n) {
        ans = new ArrayList<>();
        recursion(0,0,"",n);
        return ans;
    }
}