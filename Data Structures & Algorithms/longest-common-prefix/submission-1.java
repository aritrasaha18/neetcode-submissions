class Solution {
    public String longestCommonPrefix(String[] strs) {
        String match = strs[0];
        for(int i = 1;i<strs.length;i++){
            int j = 0;
            while(j<Math.min(strs[i].length(),match.length())){
                if(match.charAt(j)!=strs[i].charAt(j)){
                    break;
                }
                j++;
            }
            match = match.substring(0,j);
        }
        return match;
    }
}