class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> res = new ArrayList<>();
        List<String> sharedList = new ArrayList<>();

        partitionhelper(s, 0, res, sharedList);

        return res;

    }

    public void partitionhelper(String s, int sIndex, List<List<String>> res, List<String> sharedList) {
        if(sIndex == s.length()){
            res.add(new ArrayList<>(sharedList));
            return;
        }

        for(int e = sIndex; e < s.length(); e++){
            if(isPalindrome(s, sIndex, e)){
                sharedList.add(s.substring(sIndex, e+1));
                partitionhelper(s, e+1, res, sharedList);
                sharedList.remove(sharedList.size()-1);
            }
        }
    }

    public boolean isPalindrome(String s, int i, int j){
        while(i < j){
            if(s.charAt(i) != s.charAt(j)){
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
}
