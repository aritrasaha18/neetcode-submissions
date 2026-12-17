class Solution {

    public String encode(List<String> strs) {
        StringBuilder temp = new StringBuilder();
        for(String str:strs){
            temp.append(str.length()+"#"+str);
        }
        return temp.toString();
    }

    public List<String> decode(String str) {
        List<String> result = new ArrayList();
        int length = 0;
        for(int i = 0;i<str.length();i++){
            char c = str.charAt(i);
            if(c!='#'){
                length = length*10+c-'0';
            }
            else{
                result.add(str.substring(i+1,length+i+1));
                i=length+i;
                length = 0;
            }
        }
        return result;
    }
}
