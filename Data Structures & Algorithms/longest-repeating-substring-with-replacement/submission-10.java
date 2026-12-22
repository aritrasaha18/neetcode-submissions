class Solution {
    public int characterReplacement(String s, int k) {
        int maxF = 0;
        int wS = 0;
        int left = 0;
        Map<Character,Integer> map = new HashMap();
        for(int i = 0;i<s.length();i++){
            map.put(s.charAt(i),map.getOrDefault(s.charAt(i),0)+1);
            maxF = Math.max(map.get(s.charAt(i)),maxF);
            wS++;
            while(wS-maxF>k){
                wS--;
                map.put(s.charAt(left),map.get(s.charAt(left))-1);
                left++;
                for(Map.Entry<Character,Integer> entry:map.entrySet()){
                    maxF = Math.max(entry.getValue(),maxF);
                }
            }
        }
        return wS;
    }
}
