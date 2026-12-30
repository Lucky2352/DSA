class Solution {
    void recursion(int i,String s,List<String> list,StringBuilder sb){
        if(i == s.length()){
            list.add(sb.toString());
            return;
        }
            if(!Character.isDigit(s.charAt(i))){
                sb.replace(i,i+1,Character.toUpperCase(s.charAt(i))+"");
                recursion(i + 1,s,list,sb);
                sb.replace(i,i+1,Character.toLowerCase(s.charAt(i))+"");
                recursion(i + 1,s,list,sb);
            }else{
                recursion(i + 1,s,list,sb);
            }

    }
    public List<String> letterCasePermutation(String s) {
        List<String> list = new ArrayList<>();
        StringBuilder sb = new StringBuilder(s);
        recursion(0,s,list,sb);
        return list;
    }
}