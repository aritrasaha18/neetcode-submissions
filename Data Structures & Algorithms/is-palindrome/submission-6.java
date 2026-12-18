class Solution {
    public boolean isPalindrome(String s) {
        int i = 0;
        int j = s.length()-1;
        while(i<j){
            if(!Character.isLetterOrDigit(Character.toLowerCase(s.charAt(i)))){
                i++;
            }
            else if(!Character.isLetterOrDigit(Character.toLowerCase(s.charAt(j)))){
                j--;
            }
            else{
                if(Character.toLowerCase(s.charAt(i))!=Character.toLowerCase(s.charAt(j))){
                    return false;
                }
                i++;
                j--;
            }
        }
        return true;
    }
}
