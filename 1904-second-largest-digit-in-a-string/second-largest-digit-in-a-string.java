class Solution {
    public int secondHighest(String s) {
        Set<Integer> set = new HashSet<>();
        for(char ch : s.toCharArray()){
            if(Character.isDigit(ch)){
                set.add(ch - '0');
            }
        }
        List<Integer> list = new ArrayList<>();
        
        for(int i : set){
            list.add(i);
        }
        Collections.sort(list);
        if(list.size() < 2)return -1;
        return list.get(list.size() - 2);
    }
}