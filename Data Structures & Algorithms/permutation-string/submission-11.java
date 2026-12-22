class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if(s1.length()>s2.length()){
            return false;
        }
        int[] count1 = new int[26];
        for(int i = 0;i<s1.length();i++){
            count1[s1.charAt(i)-'a']++;
        }
        int matches = 0;
        for(int i = 0;i<26;i++){
            if(count1[i]==0) matches++;
        }
        int left = 0;
        int[] count2 = new int[26];
        for(int i = 0;i<s2.length();i++){
            if(i-left+1>s1.length()){
                int out = s2.charAt(left)-'a';
                count2[out]--;
                if(count2[out]==count1[out]) matches++;
                else if(count2[out]==count1[out]-1)matches--;
                left++;
            }
            int in = s2.charAt(i)-'a';
            count2[in]++;
            if(count2[in]==count1[in]) matches++;
            else if(count2[in]==count1[in]+1)matches--;
            if(matches==26) return true;
        }
        return matches==26;
    }
}
