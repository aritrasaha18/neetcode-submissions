class Solution {
    public String minWindow(String s, String t) {
        Map<Character, Integer> target = new HashMap();
        Map<Character, Integer> window = new HashMap();
        int minSize = Integer.MAX_VALUE;
        String result = "";
        for (int i = 0; i < t.length(); i++) {
            target.put(t.charAt(i),target.getOrDefault(t.charAt(i), 0) + 1);
        }

        int have = 0;
        int left = 0;
        int need = target.size();
        for (int i = 0; i < s.length(); i++) {
            if (target.containsKey(s.charAt(i))) {
                window.put(s.charAt(i),window.getOrDefault(s.charAt(i), 0) + 1);
                if (target.get(s.charAt(i)).equals(window.get(s.charAt(i)))) {
                    have++;
                }
            }

            while (have == need) {
                if (window.containsKey(s.charAt(left))) {
                    window.put(s.charAt(left), window.get(s.charAt(left)) - 1);
                    if (window.get(s.charAt(left)) < target.get(s.charAt(left))) {
                        have--;
                    }
                }
                if(i-left+1<minSize){
                    minSize = i-left+1;
                    result = s.substring(left,i+1);
                }
                left++;
            }
        }
        return result;
    }
}