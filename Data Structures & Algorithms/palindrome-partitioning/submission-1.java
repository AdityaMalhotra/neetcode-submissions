class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> result = new ArrayList<>();
        dfs(0,new ArrayList<>(),result,s);
        return result;
    }

    private void dfs(int start, List<String> current, List<List<String>> result, String s){
        if(start >= s.length()){
            result.add(new ArrayList<>(current));
            return;
        }
        for(int i = start;i<s.length();i++){
            if(isPalindrome(s,start,i)){
                current.add(s.substring(start,i+1));
                dfs(i+1,current,result,s);
                current.remove(current.size()-1);
            }
        }
    }

    private boolean isPalindrome(String s, int start, int end){
        while(start<end){
            if(s.charAt(start)!=s.charAt(end)){
                return false;
            }
            start++;
            end--;
        }
        return true;
    }
}
