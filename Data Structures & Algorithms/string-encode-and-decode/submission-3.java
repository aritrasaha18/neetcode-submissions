class Solution {

    public String encode(List<String> strs) {
        StringBuilder result = new StringBuilder();
        for(String str:strs){
            String temp = Integer.toString(str.length());
            result.append(temp).append("#").append(str);
        }
        System.out.println(result);
        return result.toString();
    }

    public List<String> decode(String str) {
        List<String> result = new ArrayList<>();
        for(int i = 0;i<str.length();i++){
            int num = 0;
            StringBuilder res = new StringBuilder();
            if(Character.isDigit(str.charAt(i))){
                while(i<str.length() && str.charAt(i)!='#'){
                    num = num*10+(str.charAt(i)-'0');
                    i++;
                }
            }
            i++;
            for(int j = 0;j<num;j++){
                res.append(str.charAt(i));
                i++;
            }
            i--;
            result.add(res.toString());
        }
        return result;
    }
}
