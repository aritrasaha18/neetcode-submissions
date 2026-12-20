class Solution {
    public int lengthOfLongestSubstring(String s) {
        int res = 0;
        for(int l = 0;l<s.length();l++){
            Set<Character> set = new HashSet<>();
            for(int r = l;r<s.length();r++){
                if(set.contains(s.charAt(r))){
                    break;
                }
                set.add(s.charAt(r));
            }
            res = Math.max(res,set.size());
        }
        return res;
    }
}
