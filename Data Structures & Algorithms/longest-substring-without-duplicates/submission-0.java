class Solution {
    public int lengthOfLongestSubstring(String s) {
        Map<Character,Integer> map = new HashMap();
        int l = 0;
        int max = 0;
        for(int i = 0;i<s.length();i++){
            if(map.containsKey(s.charAt(i))){
                l = Math.max(map.get(s.charAt(i))+1,l);
            }
            map.put(s.charAt(i),i);
            max = Math.max(max,i-l+1);
        }
        return max;
    }
}
