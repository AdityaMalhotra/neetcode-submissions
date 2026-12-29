class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        Set<Integer> visited = new HashSet();
        dfs(nums,visited,new ArrayList<>(),result);
        return result;
    }

    private void dfs(int[] nums, Set<Integer> visited, List<Integer> current, List<List<Integer>> result){
        if(visited.size() == nums.length){
            result.add(new ArrayList<>(current));
        }

        for(int i = 0;i<nums.length;i++){
            if(!visited.contains(nums[i])){
                current.add(nums[i]);
                visited.add(nums[i]);
                dfs(nums,visited,current,result);
                current.remove(current.size()-1);
                visited.remove(nums[i]);
            }
        }
    }
}
