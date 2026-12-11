class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        dfs(0,nums,new ArrayList<>(),result);
        return result;
    }

    private void dfs(int start, int[] nums, List<Integer> currentList, List<List<Integer>> result){
        result.add(new ArrayList(currentList));
        for(int i = start;i<nums.length;i++){
            currentList.add(nums[i]);
            dfs(i+1,nums,currentList,result);
            currentList.remove(currentList.size()-1);
        }
    }
}
