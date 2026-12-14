class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> result = new ArrayList<>();
        dfs(0,nums,new ArrayList<>(),result,target,0);
        return result;
    }

    private void dfs(int start,int[] nums,List<Integer> currentList,List<List<Integer>> result,int target,int sum){
        if(sum == target){
            result.add(new ArrayList<>(currentList));
            return;
        }else if(sum > target){
            return;
        }
        for(int i=start;i<nums.length;i++){
            currentList.add(nums[i]);
            dfs(i,nums,currentList,result,target,sum+nums[i]);
            currentList.remove(currentList.size()-1);
        }
    }
}
