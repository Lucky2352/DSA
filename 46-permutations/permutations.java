class Solution {
    List<List<Integer>> ans;
    void recursion(int[] nums,List<Integer> list,boolean visited[]){
        if(list.size() == nums.length){
            ans.add(new ArrayList<>(list));
            return;
        }
        for(int i = 0;i < nums.length;i++){
            if(!visited[i]){
            list.add(nums[i]);
            visited[i] = true;
            recursion(nums,list,visited);
            list.remove(list.size() - 1);
            visited[i] = false;
            }
        }
    }
    public List<List<Integer>> permute(int[] nums) {
        ans = new ArrayList<>();
        boolean visited[] = new boolean[nums.length];
        recursion(nums,new ArrayList<>(),visited);
        return ans;
    }
}