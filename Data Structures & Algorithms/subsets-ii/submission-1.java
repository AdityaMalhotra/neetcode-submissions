class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(nums);
        dfs(0,nums,new ArrayList<>(),result);
        return result;
    }

    private void dfs(int start, int[] nums, List<Integer> current, List<List<Integer>> result){
        result.add(new ArrayList<>(current));
        for(int i = start; i< nums.length;i++){
            if(i>start && nums[i] == nums[i-1]){
                continue;
            }
            current.add(nums[i]);
            dfs(i+1,nums,current,result);
            current.remove(current.size()-1);
        }
    }
}
