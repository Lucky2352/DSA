class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int j = 0;
        for(int i = 0; i < words.length; i++){
            String cur = words[i];
            for(int k = 0; k < cur.length(); k++){
                if(j >= s.length()) return false;
                if(s.charAt(j) == cur.charAt(k)){
                    j++;
                }else{
                    return false;
                }
            }
            if(j == s.length()) return true;
        }
        return false;
    }
}