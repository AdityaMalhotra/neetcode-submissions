class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>();
        dfs(n,new StringBuilder(),result,0,0);
        return result;
    }
    private void dfs(int n, StringBuilder current, List<String> result, int open, int closed){
        if(open==n && closed == n){
            result.add(current.toString());
            return;
        }
        if(open < n){
            current.append("(");
            dfs(n,current,result,open+1,closed);
            current.deleteCharAt(current.length()-1);
        }
        if(closed < open){
            current.append(")");
            dfs(n,current,result,open,closed+1);
            current.deleteCharAt(current.length()-1);
        }
    }
}
