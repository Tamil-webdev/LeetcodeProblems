class Solution {
    public int firstMatchingIndex(String s) {
        int result = -1;
        int mid = s.length()/2;

        int i=0;

        while(i<=mid){
            if(s.charAt(i) == s.charAt(s.length()-i-1)){
                result = i;
                break;
            }
            i++;
        }

        return result;
    }
}