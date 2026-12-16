class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()){
            return false;
        }
        int[] count = new int[26];
        for(int i = 0;i<s.length();i++){
            char charS = s.charAt(i);
            char charT = t.charAt(i);
            count[charS-'a']++;
            count[charT-'a']--;
        }
        for(int i = 0;i<count.length;i++){
            if(count[i]!=0){
                return false;
            }
        }
        return true;
    }
}
