class Solution {
    void recursion(int i,int[] nums,List<Integer> list,List<List<Integer>> ans){
        if(i >= nums.length){
            ans.add(new ArrayList<>(list));
            return;
        }
        list.add(nums[i]);
        recursion(i+1,nums,list,ans);
        while(i < nums.length - 1 && nums[i] == nums[i + 1])i++;
        list.remove(list.size() - 1);
        recursion(i+1,nums,list,ans);
    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<Integer> list = new ArrayList<>();
        List<List<Integer>> ans = new ArrayList<>();
        recursion(0,nums,list,ans);
        return ans;
    } 
}