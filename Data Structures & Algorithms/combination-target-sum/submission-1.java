class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> result = new ArrayList<>();
        dfs(0,nums,target,new ArrayList<>(),result,0);
        return result;
    }
    private void dfs(int start,int[] nums, int target, List<Integer> current, List<List<Integer>> result, int sum){
        if(sum == target){
            result.add(new ArrayList(current));
            return;
        }else if(sum > target){
            return;
        }

        for(int i = start;i<nums.length;i++){
            current.add(nums[i]);
            dfs(i,nums,target,current,result,sum+nums[i]);
            current.remove(current.size()-1);
        }
    }
}
