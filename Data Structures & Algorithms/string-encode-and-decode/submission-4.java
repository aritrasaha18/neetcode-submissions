class Solution {

    public String encode(List<String> strs) {
        StringBuilder res = new StringBuilder();
        for(String str:strs){
            res.append(str.length()).append("#").append(str);
        }
        return res.toString();
    }

    public List<String> decode(String str) {
        List<String> result = new ArrayList();
        int i = 0;
        while(i<str.length()){
            int length = 0;
            while(str.charAt(i)!='#'){
                length=length*10+(str.charAt(i)-'0');
                i++;
            }
            result.add(str.substring(i+1,i+length+1));
            i = i+length+1;
        }
        return result;
    }
}
