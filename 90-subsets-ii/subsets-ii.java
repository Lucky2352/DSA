class Solution {
    void recursion(int i,int[] nums,List<Integer> list,Set<List<Integer>> ans){
        if(i >= nums.length){
            ans.add(new ArrayList<>(list));
            return;
        }
        list.add(nums[i]);
        recursion(i+1,nums,list,ans);
        list.remove(list.size() - 1);
        recursion(i+1,nums,list,ans);
    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        Set<List<Integer>> ans = new HashSet<>();
        recursion(0,nums,new ArrayList<>(),ans);
        return new ArrayList<>(ans);
    }
}