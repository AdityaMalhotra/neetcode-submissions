class Solution {

    Map<Character,String> map = new HashMap<>();

    public List<String> letterCombinations(String digits) {
        List<String> result = new ArrayList<>();
        if(digits.isEmpty()){
            return result;
        }
        populateMap();
        dfs(0,digits,new StringBuilder(),result);
        return result;
    }

    private void dfs(int index, String digits, StringBuilder current, List<String> result){
        if(index>=digits.length()){
            result.add(new String(current.toString()));
            return;
        }
        
        char digit = digits.charAt(index);
        String associatedString = map.get(digit);
        for(int j = 0;j<associatedString.length();j++){
            current.append(associatedString.charAt(j));
            dfs(index+1,digits,current,result);
            current.deleteCharAt(current.length()-1);
        }
    }

    private void populateMap(){
        this.map.put('2',"abc");
        map.put('3',"def");
        map.put('4',"ghi");
        map.put('5',"jkl");
        map.put('6',"mno");
        map.put('7',"pqrs");
        map.put('8',"tuv");
        map.put('9',"wxyz");
    }
}
