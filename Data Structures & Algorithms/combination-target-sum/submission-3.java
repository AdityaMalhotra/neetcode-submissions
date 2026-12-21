class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> result = new ArrayList<>();
        dfs(0,nums,target,new ArrayList<>(), result);
        return result;
    }

    private void dfs(int start,int[] nums, int remaining, List<Integer> current, List<List<Integer>> result){
        if(remaining == 0){
            result.add(new ArrayList<>(current));
            return;
        }else if(remaining < 0){
            return;
        }

        for(int i = start;i<nums.length;i++){
            current.add(nums[i]);
            dfs(i,nums,remaining-nums[i],current,result);
            current.remove(current.size()-1);
        }
    }
}
