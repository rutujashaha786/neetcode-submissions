class Solution {
    public List<String> letterCombinations(String digits) {
         

        List<String> res = new ArrayList<>();
        if (digits.length() == 0) return res;

        String[] digitToChar = {"", "", "abc", "def", "ghi", "jkl", "mno", "qprs", "tuv", "wxyz"};

        letterCombinationsHelper(digits, 0, res, "", digitToChar);

        return res;
        
    }

    public void letterCombinationsHelper(String digits, int i, List<String> res, String str, String[] digitToChar){
        if(i == digits.length()){
            res.add(str);
            return;
        }

        String digitStr = digitToChar[digits.charAt(i) - '0'];
        for(int j = 0; j < digitStr.length(); j++){
            letterCombinationsHelper(digits, i + 1, res, str + digitStr.charAt(j), digitToChar);
        }

    }
}
