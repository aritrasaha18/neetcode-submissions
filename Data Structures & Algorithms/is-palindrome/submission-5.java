class Solution {
    public boolean isPalindrome(String s) {
        int n = s.length();
        int j = n-1;
        int i = 0;
        while(i<j){
            char p = Character.toLowerCase(s.charAt(i));
            char q = Character.toLowerCase(s.charAt(j));
            if(!Character.isLetterOrDigit(p)){
                i++;
                continue;
            }
            else if(!Character.isLetterOrDigit(q)){
                j--;
                continue;
            }
            else{
                if(p!=q){
                    return false;
                }
            }
            i++;
            j--;
        }
        return true;
    }
}
