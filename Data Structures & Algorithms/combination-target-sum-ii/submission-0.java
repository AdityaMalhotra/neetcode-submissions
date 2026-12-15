class Solution {

    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(candidates);
        dfs(0,candidates,target,new ArrayList<>(),0,result);
        return result;
    }

    private void dfs(int start,int[] candidates,int target,List<Integer> current,int sum, List<List<Integer>> result){
        if(sum == target){
            result.add(new ArrayList<>(current));
            return;
        }else if(sum > target){
            return;
        }
        for(int i = start;i<candidates.length;i++){
            if(i <= start || candidates[i]!=candidates[i-1]){
                current.add(candidates[i]);
                dfs(i+1,candidates,target,current,sum+candidates[i],result);
                current.remove(current.size()-1);
            }
        }
    }
}
