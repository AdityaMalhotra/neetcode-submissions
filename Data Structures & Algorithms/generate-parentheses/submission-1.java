class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>();
        dfs(n,0,0,result,new StringBuilder());
        return result;
    }

    private void dfs(int n, int open, int closed, List<String> result, StringBuilder current){
        if(open == n && closed == n){
            result.add(current.toString());
            return;
        }
        if(open < n) {
            current.append("(");
            dfs(n,open+1,closed,result,current);
            current.deleteCharAt(current.length()-1);
        }
        if(closed < open) {
            current.append(")");
            dfs(n,open,closed+1,result,current);
            current.deleteCharAt(current.length()-1);
        }
    }
}
