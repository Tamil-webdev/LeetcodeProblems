class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();

        if(n > t.length()){
            return false;
        }

        int with = 0;
        int without = 0;

        for(int i=0;i<t.length();i++){
            if(with < n && s.charAt(with) == t.charAt(i)){
                with++;
            }

            with = Math.max(with, without+1);

            if(without < n && s.charAt(without) == t.charAt(i)){
                without++;
            }

            if(with == n){
                return true;
            }
        }
        return false;
    }
}