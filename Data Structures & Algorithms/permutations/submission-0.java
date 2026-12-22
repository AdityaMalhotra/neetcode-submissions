class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        Set<Integer> visited = new HashSet<>();
        List<Integer> current = new ArrayList<>();
        dfs(visited,nums,current,result);
        return result;
    }
    private void dfs(Set<Integer> visited, int[] nums, List<Integer> current,List<List<Integer>> result){
        if(current.size() == nums.length){
            result.add(new ArrayList<>(current));
        }
        for(int i =0;i<nums.length;i++){
            if(!visited.contains(nums[i])){
                current.add(nums[i]);
                visited.add(nums[i]);
                dfs(visited,nums,current,result);
                current.remove(current.size()-1);
                visited.remove(nums[i]);
            }
        }
    }
}
