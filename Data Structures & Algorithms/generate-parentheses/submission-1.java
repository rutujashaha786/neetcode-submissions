class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> res = new ArrayList<>();
        generateParenthesisHelper(n, 0, 0, new StringBuilder(), res);
        return res;
    }

    public void generateParenthesisHelper(int n, int open, int close, StringBuilder sb, List<String> res){
        if(open == close && open == n){
            res.add(sb.toString());
            return;
        }

        //'(' choice
        if(open < n){
            sb.append('(');
            generateParenthesisHelper(n, open + 1, close, sb, res);
            sb.deleteCharAt(sb.length()-1); //undo open choice
        }
        

        if(close < open){
            sb.append(')');
            generateParenthesisHelper(n, open, close + 1, sb, res);
            sb.deleteCharAt(sb.length()-1); //undo closed choice
        }

    }
}
