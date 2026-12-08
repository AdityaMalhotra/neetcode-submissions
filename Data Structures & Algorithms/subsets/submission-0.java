class Solution {
    public List<List<Integer>> subsets(int[] nums) { //0-[]. 1-[1],[2],[3],2-[1,2],[2,1]
        List<List<Integer>> result = new ArrayList<>();
        helper(0,new ArrayList<>(),nums,result);
        return result;
    }

    private void helper(int start, List<Integer> current, int[] nums, List<List<Integer>> result){
        result.add(new ArrayList(current));
        for(int i = start;i<nums.length;i++){
            current.add(nums[i]);
            helper(i+1,current,nums,result);
            current.remove(current.size()-1);
        }
    }
}
